package com.Sushefa7.Nugpiz.presentation.game

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.config.GameConfig
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.DangerRose
import com.Sushefa7.Nugpiz.core.theme.HairlineBorder
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import kotlin.math.floor

@Composable
fun BoardGrid(
    state: GameUiState,
    onTap: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val shakeTarget = if (state.phase == GamePhase.MISROUTE && !state.reducedMotion) 1f else 0f
    val shake by animateFloatAsState(
        targetValue = shakeTarget,
        animationSpec = tween(90),
        label = "board-shake"
    )
    val direction = if (state.shakeTick % 2 == 0) 1f else -1f
    BoxWithConstraints(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val frame = (GameConfig.BOARD_PAD_DP + GameConfig.BOARD_BORDER_DP).toFloat()
        val available = minOf(maxWidth.value, GameConfig.BOARD_MAX_W_DP.toFloat())
        val byWidth = floor((available - 2f * frame) / GameConfig.COLS)
        val byHeight = floor((maxHeight.value - 2f * frame) / GameConfig.ROWS)
        val cell = minOf(byWidth, byHeight).coerceAtLeast(26f)
        val boardWidth = cell * GameConfig.COLS + 2f * frame
        val shape = RoundedCornerShape(20.dp)
        Surface(
            modifier = Modifier
                .width(boardWidth.dp)
                .offset(x = (shake * 6f * direction).dp)
                .shadow(12.dp, shape, clip = false),
            shape = shape,
            color = Color(0xE618181C),
            border = BorderStroke(
                width = GameConfig.BOARD_BORDER_DP.dp,
                color = if (state.phase == GamePhase.MISROUTE) {
                    DangerRose
                } else {
                    HairlineBorder
                }
            )
        ) {
            Box {
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.radialGradient(
                                listOf(AccentViolet.copy(alpha = 0.16f), Color(0x00000000))
                            )
                        )
                )
                Column(modifier = Modifier.padding(GameConfig.BOARD_PAD_DP.dp)) {
                    for (row in 0 until state.board.rows) {
                        Row {
                            for (col in 0 until state.board.cols) {
                                val index = state.board.indexOf(row, col)
                                ParcelCell(
                                    parcel = state.board.at(index),
                                    cellSize = cell,
                                    gap = GameConfig.CELL_GAP_DP.toFloat(),
                                    selected = index in state.selection,
                                    dimmed = state.selection.isNotEmpty() &&
                                        index !in state.selection,
                                    showCode = state.showCodes,
                                    reducedMotion = state.reducedMotion,
                                    pulseAlpha = 1f,
                                    onTap = { onTap(index) }
                                )
                            }
                        }
                    }
                }
                if (state.reshuffling) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(Color(0xE60E0E13)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.game_reshuffle),
                            style = MaterialTheme.typography.labelSmall,
                            color = SignalAmber
                        )
                    }
                }
                if (state.phase == GamePhase.LOADING) {
                    Box(
                        modifier = Modifier
                            .matchParentSize()
                            .background(Color(0xF2111114)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = stringResource(R.string.game_dealing),
                            style = MaterialTheme.typography.labelSmall,
                            color = TextSecondary
                        )
                    }
                }
            }
        }
    }
}
