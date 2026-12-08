package com.Sushefa7.Nugpiz.presentation.game

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.scaleOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.DangerRose
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.IconBadge
import com.Sushefa7.Nugpiz.core.ui.PrimaryButton
import com.Sushefa7.Nugpiz.core.ui.QuotaBar
import com.Sushefa7.Nugpiz.core.ui.StatItem
import com.Sushefa7.Nugpiz.core.ui.StatRow
import com.Sushefa7.Nugpiz.core.ui.formatMultiplier
import com.Sushefa7.Nugpiz.core.ui.formatNumber
import com.Sushefa7.Nugpiz.domain.model.StageResult
import com.Sushefa7.Nugpiz.presentation.dialog.PauseDialog

@Composable
fun GameScreen(
    stageIndex: Int,
    attempt: Int,
    onFinished: (StageResult, Int) -> Unit,
    onQuit: () -> Unit
) {
    val viewModel: GameViewModel = viewModel(
        factory = ServiceLocator.factory(stageIndex = stageIndex, attempt = attempt),
        key = "game-" + stageIndex + "-" + attempt
    )
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.events.collect { event ->
            onFinished(event.result, event.newStickers)
        }
    }

    DisposableEffect(Unit) {
        onDispose { viewModel.pause() }
    }

    BackHandler(enabled = true) {
        viewModel.pause()
    }

    GameContent(
        state = state,
        onParcelTap = viewModel::onParcelTap,
        onDispatch = viewModel::onDispatch,
        onPause = viewModel::pause,
        onResume = viewModel::resume,
        onQuit = {
            viewModel.abandon()
            onQuit()
        }
    )
}

@Composable
private fun GameContent(
    state: GameUiState,
    onParcelTap: (Int) -> Unit,
    onDispatch: () -> Unit,
    onPause: () -> Unit,
    onResume: () -> Unit,
    onQuit: () -> Unit
) {
    val scrim = arrayOf(
        0f to Color(0xF20E0E13),
        0.4f to Color(0xD9111114),
        1f to Color(0xF70A0A0E)
    )
    AppBackground(scrim = scrim) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 16.dp)
        ) {
            GameHeader(state = state, onPause = onPause)
            Spacer(modifier = Modifier.height(8.dp))
            Box(
                modifier = Modifier.fillMaxWidth().weight(1f),
                contentAlignment = Alignment.Center
            ) {
                BoardGrid(state = state, onTap = onParcelTap)
            }
            Spacer(modifier = Modifier.height(10.dp))
            GameStats(state)
            Spacer(modifier = Modifier.height(8.dp))
            RouteLine(state)
            Spacer(modifier = Modifier.height(10.dp))
            PrimaryButton(
                text = stringResource(R.string.game_dispatch),
                onClick = onDispatch,
                iconRes = R.drawable.ic_truck,
                enabled = state.armed,
                height = 86,
                fontSize = 21,
                disabledLabel = stringResource(R.string.cd_dispatch_disabled)
            )
            Spacer(modifier = Modifier.height(12.dp))
            BayRow(bays = state.bays, highlighted = state.selectionZone)
            Spacer(modifier = Modifier.height(10.dp))
        }

        AnimatedVisibility(
            visible = state.phase == GamePhase.MISROUTE,
            enter = fadeIn(tween(120)) + scaleIn(tween(120), initialScale = 0.9f),
            exit = fadeOut(tween(160)) + scaleOut(tween(160)),
            modifier = Modifier.align(Alignment.Center)
        ) {
            FlashChip(stringResource(R.string.game_misroute), DangerRose)
        }
        AnimatedVisibility(
            visible = state.jamFlash,
            enter = fadeIn(tween(120)),
            exit = fadeOut(tween(200)),
            modifier = Modifier.align(Alignment.Center)
        ) {
            FlashChip(stringResource(R.string.game_jam), SignalAmber)
        }
    }

    if (state.paused && state.phase != GamePhase.FINISHED) {
        PauseDialog(onResume = onResume, onMenu = onQuit)
    }
}

@Composable
private fun FlashChip(label: String, accent: Color) {
    Text(
        text = label,
        style = MaterialTheme.typography.headlineMedium,
        fontSize = 20.sp,
        color = accent,
        textAlign = TextAlign.Center,
        modifier = Modifier
            .background(Color(0xF2141418), RoundedCornerShape(14.dp))
            .border(1.5.dp, accent, RoundedCornerShape(14.dp))
            .padding(horizontal = 22.dp, vertical = 12.dp)
    )
}

@Composable
private fun GameHeader(state: GameUiState, onPause: () -> Unit) {
    val seconds = state.secondsLeft
    val minutes = seconds / 60
    val rest = seconds % 60
    val urgent = seconds <= 10
    val clockColor = when {
        state.overtime -> AccentLilac
        urgent -> DangerRose
        else -> SignalAmber
    }
    val sealsLabel = stringResource(R.string.cd_seals, state.seals, GameConfig.MAX_SEALS)
    Row(
        modifier = Modifier.fillMaxWidth().height(60.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        IconBadge(
            iconRes = R.drawable.icon_pause,
            contentDescription = stringResource(R.string.cd_pause),
            size = 48,
            iconSize = 24,
            accent = AccentLilac,
            tintIcon = false,
            onClick = onPause
        )
        Column(
            modifier = Modifier.weight(1f).padding(horizontal = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Text(
                text = stringResource(R.string.game_stage, state.stageIndex),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp,
                color = TextMuted
            )
            Text(
                text = stringResource(R.string.game_clock, minutes, rest),
                style = MaterialTheme.typography.titleMedium,
                fontSize = 20.sp,
                color = clockColor,
                modifier = Modifier.semantics { liveRegion = LiveRegionMode.Polite }
            )
            if (state.overtime) {
                Text(
                    text = stringResource(R.string.game_overtime),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 9.sp,
                    color = AccentLilac
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.semantics { stateDescription = sealsLabel }
        ) {
            for (index in 0 until GameConfig.MAX_SEALS) {
                val alive = index < state.seals
                Box(
                    modifier = Modifier
                        .size(14.dp)
                        .background(
                            if (alive) AccentLilac else Color.Transparent,
                            CircleShape
                        )
                        .border(
                            1.5.dp,
                            if (alive) AccentLilac else SurfacePressed,
                            CircleShape
                        )
                )
            }
        }
    }
}

@Composable
private fun GameStats(state: GameUiState) {
    val score by animateIntAsState(
        targetValue = state.score,
        animationSpec = tween(420),
        label = "score-count"
    )
    val multiplier = when {
        state.streak >= 6 -> 2.0f
        state.streak >= 4 -> 1.5f
        state.streak >= 2 -> 1.25f
        else -> 1.0f
    }
    val items = ArrayList<StatItem>(3)
    items.add(
        StatItem(
            label = stringResource(R.string.stat_quota),
            value = stringResource(R.string.quota_value, state.quotaDone, state.quotaTarget),
            accent = SignalAmber
        )
    )
    if (state.streak > 0) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_streak),
                value = stringResource(R.string.streak_value, formatMultiplier(multiplier)),
                accent = AccentLilac
            )
        )
    }
    items.add(
        StatItem(
            label = stringResource(R.string.stat_score),
            value = formatNumber(score),
            accent = TextPrimary
        )
    )
    val scoreLabel = stringResource(R.string.cd_score, formatNumber(score))
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .semantics { liveRegion = LiveRegionMode.Polite; contentDescription = scoreLabel },
        verticalArrangement = Arrangement.spacedBy(7.dp)
    ) {
        StatRow(items = items)
        QuotaBar(progress = state.quotaProgress, accent = SignalAmber)
    }
}
