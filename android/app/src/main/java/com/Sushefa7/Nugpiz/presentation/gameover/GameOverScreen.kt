package com.Sushefa7.Nugpiz.presentation.gameover

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.DangerRose
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.PrimaryButton
import com.Sushefa7.Nugpiz.core.ui.ScreenHeader
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton
import com.Sushefa7.Nugpiz.core.ui.StatItem
import com.Sushefa7.Nugpiz.core.ui.StatRow
import com.Sushefa7.Nugpiz.core.ui.formatNumber
import com.Sushefa7.Nugpiz.core.ui.missionText
import com.Sushefa7.Nugpiz.core.ui.outcomeTitle
import com.Sushefa7.Nugpiz.core.ui.ratingColor
import com.Sushefa7.Nugpiz.domain.model.StageResult

@Composable
fun GameOverScreen(
    result: StageResult,
    newStickers: Int,
    onPlayAgain: () -> Unit,
    onLevels: () -> Unit,
    onMenu: () -> Unit
) {
    val viewModel: GameOverViewModel = viewModel(
        factory = ServiceLocator.factory(result = result, newStickers = newStickers),
        key = "result-" + result.stageIndex + "-" + result.score + "-" + result.parcels
    )
    val state by viewModel.state.collectAsStateWithLifecycle()
    GameOverContent(
        state = state,
        onPlayAgain = onPlayAgain,
        onLevels = onLevels,
        onMenu = onMenu
    )
}

@Composable
private fun GameOverContent(
    state: GameOverUiState,
    onPlayAgain: () -> Unit,
    onLevels: () -> Unit,
    onMenu: () -> Unit
) {
    val tint = if (state.cleared) AccentViolet else DangerRose
    val scrim = arrayOf(
        0f to Color(0xF70E0E13),
        0.5f to Color(0xE616161C),
        1f to Color(0xFF0A0A0E)
    )
    val score by animateIntAsState(
        targetValue = state.score,
        animationSpec = tween(900),
        label = "result-score"
    )
    AppBackground(scrim = scrim) {
        if (state.cleared && !state.reducedMotion) {
            Confetti(modifier = Modifier.fillMaxSize())
        }
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 16.dp)
        ) {
            ScreenHeader(title = stringResource(R.string.result_title))
            Spacer(modifier = Modifier.height(10.dp))
            BentoTile(modifier = Modifier.fillMaxWidth().height(156.dp)) {
                Row(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = outcomeTitle(state.outcome),
                            style = MaterialTheme.typography.displaySmall,
                            fontSize = 26.sp,
                            letterSpacing = 2.sp,
                            color = if (state.cleared) TextPrimary else DangerRose
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = stringResource(
                                R.string.quota_value,
                                state.quotaDone,
                                state.quotaTarget
                            ),
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 15.sp,
                            color = TextSecondary
                        )
                        Text(
                            text = stringResource(R.string.stat_quota),
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 9.sp,
                            color = TextMuted
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Box(
                        modifier = Modifier
                            .size(78.dp)
                            .background(
                                Brush.radialGradient(
                                    listOf(
                                        ratingColor(state.rating).copy(alpha = 0.3f),
                                        Color(0x00000000)
                                    )
                                ),
                                CircleShape
                            )
                            .border(2.dp, ratingColor(state.rating), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = state.rating.name,
                            style = MaterialTheme.typography.displaySmall,
                            fontSize = 34.sp,
                            letterSpacing = 0.sp,
                            color = ratingColor(state.rating)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            BentoTile(modifier = Modifier.fillMaxWidth().height(86.dp)) {
                StatRow(
                    items = buildResultStats(state, score),
                    modifier = Modifier
                        .align(Alignment.Center)
                        .padding(horizontal = 12.dp),
                    spacing = 7
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            BentoTile(modifier = Modifier.fillMaxWidth().height(80.dp)) {
                Row(
                    modifier = Modifier
                        .align(Alignment.Center)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_clipboard),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(12.dp))
                    val mission = state.missionAdvanced
                    if (mission != null && state.missionDelta > 0) {
                        Column {
                            Text(
                                text = stringResource(R.string.result_mission),
                                style = MaterialTheme.typography.labelSmall,
                                fontSize = 9.sp,
                                color = SignalAmber
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = stringResource(
                                    R.string.result_mission_delta,
                                    state.missionDelta,
                                    missionText(mission)
                                ),
                                style = MaterialTheme.typography.bodyLarge,
                                fontSize = 12.5.sp,
                                color = TextSecondary,
                                maxLines = 2
                            )
                        }
                    } else {
                        Text(
                            text = stringResource(R.string.result_no_mission),
                            style = MaterialTheme.typography.labelSmall,
                            fontSize = 10.sp,
                            color = TextMuted
                        )
                    }
                }
            }
            if (state.newStickers > 0) {
                Spacer(modifier = Modifier.height(10.dp))
                BentoTile(modifier = Modifier.fillMaxWidth().height(62.dp)) {
                    Row(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Image(
                            painter = painterResource(R.drawable.sprite_4),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = stringResource(R.string.result_sticker),
                            style = MaterialTheme.typography.labelSmall,
                            color = AccentLilac
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.weight(1f))
            PrimaryButton(
                text = stringResource(R.string.play_again),
                onClick = onPlayAgain,
                iconRes = R.drawable.ic_play,
                height = 86,
                fontSize = 24,
                accentStart = tint,
                accentEnd = if (state.cleared) AccentLilac else SignalAmber
            )
            Spacer(modifier = Modifier.height(10.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    SecondaryButton(
                        text = stringResource(R.string.levels),
                        onClick = onLevels,
                        height = 52
                    )
                }
                Box(modifier = Modifier.weight(1f)) {
                    SecondaryButton(
                        text = stringResource(R.string.menu),
                        onClick = onMenu,
                        accent = AccentLilac,
                        height = 52
                    )
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.disclaimer),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 8.5.sp,
                letterSpacing = 0.8.sp,
                color = Color(0xFF5A5A66),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun buildResultStats(state: GameOverUiState, animatedScore: Int): List<StatItem> {
    val items = ArrayList<StatItem>(4)
    items.add(
        StatItem(
            label = stringResource(R.string.stat_score),
            value = formatNumber(animatedScore),
            accent = SignalAmber
        )
    )
    items.add(
        StatItem(
            label = stringResource(R.string.stat_parcels),
            value = state.parcels.toString(),
            accent = AccentLilac
        )
    )
    if (state.bestStreak > 0) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_best_streak),
                value = state.bestStreak.toString(),
                accent = TextPrimary
            )
        )
    }
    if (state.coins > 0) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_coins),
                value = formatNumber(state.coins),
                accent = SignalAmber
            )
        )
    }
    return if (items.size > 4) items.subList(0, 4) else items
}

@Composable
private fun Confetti(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition(label = "confetti")
    val fall by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(2400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "confetti-fall"
    )
    val palette = listOf(AccentViolet, AccentLilac, SignalAmber)
    Canvas(modifier = modifier) {
        for (index in 0 until 18) {
            val lane = (index * 97 % 100) / 100f
            val phase = ((index * 37 % 100) / 100f + fall) % 1f
            val x = lane * size.width
            val y = phase * size.height
            drawRect(
                color = palette[index % palette.size].copy(alpha = 0.55f),
                topLeft = Offset(x, y),
                size = Size(7f, 14f)
            )
        }
    }
}
