package com.Sushefa7.Nugpiz.presentation.menu

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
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
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.core.theme.ZoneEast
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.PrimaryButton
import com.Sushefa7.Nugpiz.core.ui.StatItem
import com.Sushefa7.Nugpiz.core.ui.StatRow
import com.Sushefa7.Nugpiz.core.ui.formatNumber

@Composable
fun MenuScreen(
    onPlay: (Int) -> Unit,
    onLevels: () -> Unit,
    onMissions: () -> Unit,
    onCollection: () -> Unit,
    onTutorial: () -> Unit,
    onSettings: () -> Unit
) {
    val viewModel: MenuViewModel = viewModel(factory = ServiceLocator.factory())
    val state by viewModel.state.collectAsStateWithLifecycle()
    MenuContent(
        state = state,
        onPlay = { onPlay(viewModel.stageToPlay()) },
        onLevels = onLevels,
        onMissions = onMissions,
        onCollection = onCollection,
        onTutorial = onTutorial,
        onSettings = onSettings
    )
}

@Composable
private fun MenuContent(
    state: MenuUiState,
    onPlay: () -> Unit,
    onLevels: () -> Unit,
    onMissions: () -> Unit,
    onCollection: () -> Unit,
    onTutorial: () -> Unit,
    onSettings: () -> Unit
) {
    val scrim = arrayOf(
        0f to Color(0xD9111114),
        0.5f to Color(0xA6111114),
        1f to Color(0xF20E0E13)
    )
    val stats = buildStats(state)
    AppBackground(scrim = scrim) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 16.dp)
        ) {
            MenuHeader(state)
            Spacer(modifier = Modifier.height(12.dp))
            HeroStrip()
            Spacer(modifier = Modifier.height(12.dp))
            BentoTile(modifier = Modifier.fillMaxWidth().height(84.dp)) {
                if (stats.size >= 2) {
                    StatRow(
                        items = stats,
                        modifier = Modifier
                            .align(Alignment.Center)
                            .padding(horizontal = 12.dp)
                    )
                } else {
                    Text(
                        text = stringResource(R.string.menu_no_shift),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextMuted,
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f).heightIn(min = 116.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BentoTile(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(R.string.levels),
                    caption = stringResource(
                        R.string.caption_stage_of,
                        state.highestStage,
                        state.totalStages
                    ),
                    iconRes = R.drawable.ic_map,
                    accent = AccentLilac,
                    onClick = onLevels
                )
                BentoTile(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(R.string.missions),
                    caption = missionCaption(state),
                    iconRes = R.drawable.ic_clipboard,
                    accent = SignalAmber,
                    onClick = onMissions
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth().weight(1f).heightIn(min = 116.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                BentoTile(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(R.string.collection),
                    caption = stringResource(
                        R.string.caption_stickers,
                        state.stickersOwned,
                        state.stickersTotal
                    ),
                    iconRes = R.drawable.ic_truck,
                    accent = ZoneEast,
                    onClick = onCollection
                )
                BentoTile(
                    modifier = Modifier.weight(1f).fillMaxHeight(),
                    title = stringResource(R.string.tutorial),
                    caption = stringResource(R.string.caption_tutorial_steps),
                    iconRes = R.drawable.ic_book,
                    accent = AccentViolet,
                    onClick = onTutorial
                )
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = stringResource(R.string.menu_hint),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.sp,
                color = TextMuted,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(10.dp))
            PlayTile(onPlay)
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth().height(44.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onSettings) {
                    Text(
                        text = stringResource(R.string.settings),
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = stringResource(R.string.disclaimer),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 8.5.sp,
                    letterSpacing = 0.8.sp,
                    color = Color(0xFF5A5A66),
                    textAlign = TextAlign.End,
                    modifier = Modifier.width(150.dp)
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
        }
    }
}

@Composable
private fun PlayTile(onPlay: () -> Unit) {
    val transition = rememberInfiniteTransition(label = "play-sweep")
    val sweep by transition.animateFloat(
        initialValue = -0.4f,
        targetValue = 1.4f,
        animationSpec = infiniteRepeatable(
            animation = tween(2600, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "play-highlight"
    )
    Box(modifier = Modifier.fillMaxWidth().height(92.dp)) {
        PrimaryButton(
            text = stringResource(R.string.play),
            onClick = onPlay,
            iconRes = R.drawable.ic_play,
            height = 92,
            fontSize = 30
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0f to Color(0x00FFFFFF),
                            (sweep - 0.2f).coerceIn(0f, 1f) to Color(0x00FFFFFF),
                            sweep.coerceIn(0f, 1f) to Color(0x24FFFFFF),
                            (sweep + 0.2f).coerceIn(0f, 1f) to Color(0x00FFFFFF),
                            1f to Color(0x00FFFFFF)
                        )
                    )
                )
        )
    }
}

@Composable
private fun MenuHeader(state: MenuUiState) {
    Row(
        modifier = Modifier.fillMaxWidth().height(60.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(46.dp)
                .background(
                    Brush.verticalGradient(listOf(Color(0xE62A2A33), Color(0xE616161B))),
                    RoundedCornerShape(14.dp)
                )
                .border(1.dp, Color(0x1FFFFFFF), RoundedCornerShape(14.dp)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.icon_home),
                contentDescription = stringResource(R.string.cd_home),
                contentScale = ContentScale.Fit,
                modifier = Modifier.size(26.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = stringResource(R.string.app_title),
            style = MaterialTheme.typography.headlineMedium,
            color = TextPrimary
        )
        Spacer(modifier = Modifier.weight(1f))
        if (state.coins > 0) {
            Row(
                modifier = Modifier
                    .background(Color(0xCC1F1F24), RoundedCornerShape(14.dp))
                    .border(1.dp, SignalAmber.copy(alpha = 0.22f), RoundedCornerShape(14.dp))
                    .padding(horizontal = 12.dp, vertical = 7.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(R.drawable.ic_box),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(SignalAmber),
                    modifier = Modifier.size(15.dp)
                )
                Spacer(modifier = Modifier.width(7.dp))
                Text(
                    text = formatNumber(state.coins),
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 16.sp,
                    color = SignalAmber
                )
            }
        }
    }
}

@Composable
private fun HeroStrip() {
    Row(
        modifier = Modifier.fillMaxWidth().height(96.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Image(
            painter = painterResource(R.drawable.logo),
            contentDescription = stringResource(R.string.cd_logo),
            contentScale = ContentScale.Fit,
            modifier = Modifier.size(82.dp)
        )
        Spacer(modifier = Modifier.width(14.dp))
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = stringResource(R.string.menu_shift_ready),
                style = MaterialTheme.typography.labelSmall,
                color = AccentLilac
            )
            Text(
                text = stringResource(R.string.menu_brief),
                style = MaterialTheme.typography.bodyLarge,
                fontSize = 14.sp,
                color = TextSecondary
            )
        }
    }
}

@Composable
private fun missionCaption(state: MenuUiState): String = when {
    state.missionsReady > 0 -> stringResource(R.string.caption_missions_ready, state.missionsReady)
    state.missionsActive > 0 -> stringResource(R.string.caption_missions_active, state.missionsActive)
    else -> stringResource(R.string.caption_missions_none)
}

@Composable
private fun buildStats(state: MenuUiState): List<StatItem> {
    val items = ArrayList<StatItem>(3)
    if (state.bestScore > 0) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_best),
                value = formatNumber(state.bestScore),
                accent = SignalAmber
            )
        )
    }
    if (state.highestStage > 1) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_stage),
                value = stringResource(R.string.quota_value, state.highestStage, state.totalStages),
                accent = AccentLilac
            )
        )
    }
    val rating = state.lastRating
    if (rating != null) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_rating),
                value = rating.name,
                accent = ZoneEast
            )
        )
    }
    if (items.size < 3 && state.coins > 0) {
        items.add(
            StatItem(
                label = stringResource(R.string.stat_coins),
                value = formatNumber(state.coins),
                accent = SignalAmber
            )
        )
    }
    return if (items.size > 3) items.subList(0, 3) else items
}
