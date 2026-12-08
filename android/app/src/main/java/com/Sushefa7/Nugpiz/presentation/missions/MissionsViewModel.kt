package com.Sushefa7.Nugpiz.presentation.missions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.Sushefa7.Nugpiz.domain.model.MissionId
import com.Sushefa7.Nugpiz.domain.repository.CatalogRepository
import com.Sushefa7.Nugpiz.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class MissionCard(
    val id: MissionId,
    val done: Int,
    val target: Int,
    val reward: Int,
    val claimed: Boolean
) {
    val ready: Boolean get() = !claimed && done >= target
    val progress: Float get() = if (target <= 0) 0f else done.toFloat() / target.toFloat()
}

data class MissionsUiState(
    val cards: List<MissionCard> = emptyList(),
    val coins: Int = 0,
    val allClaimed: Boolean = false
)

class MissionsViewModel(
    private val progress: ProgressRepository,
    private val catalog: CatalogRepository
) : ViewModel() {

    private val _state = MutableStateFlow(MissionsUiState())
    val state: StateFlow<MissionsUiState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            progress.profile.collect { profile ->
                val open = catalog.missions
                    .filter { it.id !in profile.missionsClaimed }
                    .take(3)
                    .map { mission ->
                        MissionCard(
                            id = mission.id,
                            done = profile.progressOf(mission.id).coerceAtMost(mission.target),
                            target = mission.target,
                            reward = mission.reward,
                            claimed = false
                        )
                    }
                _state.value = MissionsUiState(
                    cards = open,
                    coins = profile.coins,
                    allClaimed = open.isEmpty()
                )
            }
        }
    }

    fun claim(id: MissionId) {
        progress.claimMission(id)
    }
}
