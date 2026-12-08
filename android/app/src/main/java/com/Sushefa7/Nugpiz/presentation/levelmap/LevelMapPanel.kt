package com.Sushefa7.Nugpiz.presentation.levelmap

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
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.ScreenHeader
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton

@Composable
fun LevelMapPanel(
    onStage: (Int) -> Unit,
    onMenu: () -> Unit
) {
    val viewModel: LevelMapViewModel = viewModel(factory = ServiceLocator.factory())
    val state by viewModel.state.collectAsStateWithLifecycle()
    val scrim = arrayOf(
        0f to Color(0xF20E0E13),
        0.5f to Color(0xD9111114),
        1f to Color(0xF70A0A0E)
    )
    AppBackground(scrim = scrim) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 16.dp)
        ) {
            ScreenHeader(
                title = stringResource(R.string.level_map_title),
                leadingDescription = stringResource(R.string.cd_back),
                onLeading = onMenu
            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                modifier = Modifier.fillMaxWidth().weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(state.nodes) { node ->
                    StageCard(node = node, onStage = onStage)
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                accent = AccentLilac,
                height = 56
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun StageCard(node: StageNode, onStage: (Int) -> Unit) {
    val accent = when {
        !node.unlocked -> TextMuted
        node.current -> AccentViolet
        else -> AccentLilac
    }
    BentoTile(
        modifier = Modifier.fillMaxWidth().height(118.dp),
        accent = accent,
        onClick = if (node.unlocked) {
            { onStage(node.index) }
        } else {
            null
        }
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (node.unlocked) {
                Box(
                    modifier = Modifier
                        .size(38.dp)
                        .background(accent.copy(alpha = 0.16f), CircleShape)
                        .border(1.5.dp, accent.copy(alpha = 0.7f), CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = node.index.toString(),
                        style = MaterialTheme.typography.titleMedium,
                        fontSize = 17.sp,
                        color = accent
                    )
                }
            } else {
                Image(
                    painter = painterResource(R.drawable.ic_lock),
                    contentDescription = stringResource(R.string.cd_locked),
                    colorFilter = ColorFilter.tint(TextMuted),
                    modifier = Modifier.size(24.dp)
                )
            }
            Text(
                text = stringResource(R.string.level_zones, node.zones, node.quota),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                color = TextMuted
            )
            if (node.unlocked) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    for (star in 1..3) {
                        Image(
                            painter = painterResource(R.drawable.ic_star),
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(
                                if (star <= node.stars) SignalAmber else SurfacePressed
                            ),
                            modifier = Modifier.size(13.dp)
                        )
                    }
                }
            } else {
                Text(
                    text = stringResource(R.string.level_locked),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 9.sp,
                    color = TextPrimary.copy(alpha = 0.4f)
                )
            }
        }
    }
}
