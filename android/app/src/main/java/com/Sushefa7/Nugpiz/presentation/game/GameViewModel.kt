package com.Sushefa7.Nugpiz.presentation.game

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.domain.model.StageConfig
import com.Sushefa7.Nugpiz.domain.model.StageOutcome
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.domain.model.Zone
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import com.Sushefa7.Nugpiz.domain.repository.SettingsRepository
import com.Sushefa7.Nugpiz.domain.usecase.DispatchGroupUseCase
import com.Sushefa7.Nugpiz.domain.usecase.EvaluateStageUseCase
import com.Sushefa7.Nugpiz.domain.usecase.FindGroupUseCase
import com.Sushefa7.Nugpiz.domain.usecase.GenerateBoardUseCase
import com.Sushefa7.Nugpiz.domain.usecase.ScoreGroupUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlin.math.ceil
import kotlin.random.Random

data class GameFinished(val result: StageResult, val newStickers: Int)

class GameViewModel(
    private val progress: ProgressRepository,
    private val settings: SettingsRepository,
    catalog: CatalogRepository,
    stageIndex: Int,
    attempt: Int
) : ViewModel() {

    private val findGroup = FindGroupUseCase()
    private val generateBoard = GenerateBoardUseCase(findGroup)
    private val dispatchGroup = DispatchGroupUseCase()
    private val scoreGroup = ScoreGroupUseCase()
    private val evaluateStage = EvaluateStageUseCase()

    private val stage: StageConfig = catalog.stage(stageIndex)
    private val seed: Long = generateBoard.seedFor(stageIndex, attempt)
    private val random = Random(seed)

    private val _state = MutableStateFlow(GameUiState())
    val state: StateFlow<GameUiState> = _state.asStateFlow()

    private val _events = Channel<GameFinished>(Channel.BUFFERED)
    val events: Flow<GameFinished> = _events.receiveAsFlow()

    private var loop: Job? = null
    private var nextId = 1000
    private var feedCount = 0
    private var misroutes = 0
    private var priorityDispatched = 0
    private var overtimeUsed = false
    private val bayLoads = HashMap<Zone, Int>()

    init {
        val options = settings.settings.value
        val board = generateBoard(stage, seed)
        nextId = board.cells.size + 2000
        val bayTarget = ceil(stage.quota.toDouble() / stage.zones.size).toInt()
        _state.value = GameUiState(
            stageIndex = stage.index,
            seed = seed,
            board = board,
            phase = GamePhase.LOADING,
            quotaTarget = stage.quota,
            millisLeft = if (options.extendedShift) {
                GameConfig.SHIFT_MS_EXTENDED
            } else {
                GameConfig.SHIFT_MS_STANDARD
            },
            showCodes = options.zoneCodes,
            reducedMotion = options.reducedMotion,
            bays = stage.zones.map { BayState(it, 0, bayTarget) }
        )
        viewModelScope.launch {
            delay(GameConfig.DEAL_ANIM_MS)
            _state.value = _state.value.copy(phase = GamePhase.IDLE)
            startTimer()
        }
    }

    fun onParcelTap(index: Int) {
        val current = _state.value
        if (current.busy || current.paused) return
        val group = findGroup(current.board, index)
        if (group.size < 2) {
            registerMisroute()
            return
        }
        if (current.selection == group) {
            dispatchSelection()
            return
        }
        val zone = findGroup.zoneOf(current.board, index) ?: return
        val laneBonus = scoreGroup.inLane(current.board, stage, zone, group)
        val priority = group.count { current.board.at(it)?.isPriority == true }
        _state.value = current.copy(
            selection = group,
            selectionZone = zone,
            selectionLaneBonus = laneBonus,
            selectionPayout = scoreGroup(group.size, zone, current.streak, laneBonus, priority),
            phase = GamePhase.SELECTED
        )
    }

    fun onDispatch() {
        val current = _state.value
        if (current.busy || current.paused) return
        if (current.selection.size < 2) {
            registerMisroute()
            return
        }
        dispatchSelection()
    }

    fun pause() {
        if (_state.value.phase == GamePhase.FINISHED) return
        _state.value = _state.value.copy(paused = true)
    }

    fun resume() {
        if (_state.value.phase == GamePhase.FINISHED) return
        _state.value = _state.value.copy(paused = false)
    }

    fun abandon() {
        loop?.cancel()
        loop = null
        _state.value = _state.value.copy(phase = GamePhase.FINISHED, paused = false)
    }

    private fun dispatchSelection() {
        val current = _state.value
        val zone = current.selectionZone ?: return
        val group = current.selection
        val payout = current.selectionPayout
        val priority = group.count { current.board.at(it)?.isPriority == true }
        priorityDispatched += priority
        val streak = current.streak + 1
        bayLoads[zone] = (bayLoads[zone] ?: 0) + group.size
        _state.value = current.copy(
            phase = GamePhase.DISPATCHING,
            score = current.score + payout,
            quotaDone = current.quotaDone + group.size,
            parcels = current.parcels + group.size,
            streak = streak,
            bestStreak = maxOf(current.bestStreak, streak),
            bays = current.bays.map { it.copy(loaded = bayLoads[it.zone] ?: 0) }
        )
        viewModelScope.launch {
            delay(GameConfig.DISPATCH_ANIM_MS)
            val before = _state.value
            val outcome = dispatchGroup(before.board, group, stage, random, nextId, feedCount)
            nextId = outcome.nextId
            feedCount = outcome.feedCount
            var jams = before.jams
            if (outcome.jammedColumn >= 0) jams += 1
            _state.value = before.copy(
                board = outcome.board,
                selection = emptySet(),
                selectionZone = null,
                selectionPayout = 0,
                selectionLaneBonus = false,
                jams = jams,
                jamFlash = outcome.jammedColumn >= 0,
                phase = GamePhase.IDLE
            )
            if (outcome.jammedColumn >= 0) {
                delay(700L)
                _state.value = _state.value.copy(jamFlash = false)
            }
            ensurePlayable()
            checkEnd()
        }
    }

    private fun registerMisroute() {
        val current = _state.value
        misroutes += 1
        val seals = (current.seals - 1).coerceAtLeast(0)
        _state.value = current.copy(
            phase = GamePhase.MISROUTE,
            seals = seals,
            streak = 0,
            selection = emptySet(),
            selectionZone = null,
            selectionPayout = 0,
            selectionLaneBonus = false,
            shakeTick = current.shakeTick + 1
        )
        viewModelScope.launch {
            delay(GameConfig.MISROUTE_ANIM_MS)
            if (_state.value.phase == GamePhase.MISROUTE) {
                _state.value = _state.value.copy(phase = GamePhase.IDLE)
            }
            checkEnd()
        }
    }

    private suspend fun ensurePlayable() {
        if (generateBoard.hasAnyGroup(_state.value.board)) return
        _state.value = _state.value.copy(reshuffling = true)
        delay(GameConfig.RESHUFFLE_ANIM_MS)
        var board = generateBoard.refillTopRows(_state.value.board, stage, random, nextId)
        nextId += board.cols * 2
        var guard = 0
        while (!generateBoard.hasAnyGroup(board) && guard < GameConfig.GENERATION_ATTEMPTS) {
            board = generateBoard.refillTopRows(board, stage, random, nextId)
            nextId += board.cols * 2
            guard += 1
        }
        _state.value = _state.value.copy(board = board, reshuffling = false)
    }

    private fun startTimer() {
        loop?.cancel()
        loop = viewModelScope.launch {
            while (isActive) {
                delay(GameConfig.TICK_MS)
                val current = _state.value
                if (current.phase == GamePhase.FINISHED) break
                if (current.paused) continue
                val left = current.millisLeft - GameConfig.TICK_MS
                if (left > 0L) {
                    _state.value = current.copy(millisLeft = left)
                    continue
                }
                val ratio = if (current.quotaTarget > 0) {
                    current.quotaDone.toFloat() / current.quotaTarget.toFloat()
                } else {
                    0f
                }
                if (!overtimeUsed && ratio >= GameConfig.OVERTIME_QUOTA_RATIO) {
                    overtimeUsed = true
                    _state.value = current.copy(
                        millisLeft = GameConfig.OVERTIME_MS,
                        overtime = true
                    )
                    continue
                }
                _state.value = current.copy(millisLeft = 0L)
                finish(StageOutcome.CUTOFF)
                break
            }
        }
    }

    private fun checkEnd() {
        val current = _state.value
        if (current.phase == GamePhase.FINISHED) return
        when {
            current.quotaDone >= current.quotaTarget -> finish(StageOutcome.CLEARED)
            current.seals <= 0 -> finish(StageOutcome.SEALS)
            current.jams >= GameConfig.MAX_JAMS -> finish(StageOutcome.JAMMED)
        }
    }

    private fun finish(outcome: StageOutcome) {
        val current = _state.value
        if (current.phase == GamePhase.FINISHED) return
        loop?.cancel()
        loop = null
        _state.value = current.copy(phase = GamePhase.FINISHED, selection = emptySet())
        val result = evaluateStage(
            stage = stage,
            outcome = outcome,
            score = current.score,
            parcels = current.parcels,
            bestStreak = current.bestStreak,
            quotaDone = current.quotaDone,
            misroutes = misroutes,
            priorityDispatched = priorityDispatched,
            usedOvertime = overtimeUsed
        )
        val stickers = progress.applyResult(result)
        viewModelScope.launch {
            _events.send(GameFinished(result, stickers.size))
        }
    }

    override fun onCleared() {
        loop?.cancel()
        loop = null
        super.onCleared()
    }
}
