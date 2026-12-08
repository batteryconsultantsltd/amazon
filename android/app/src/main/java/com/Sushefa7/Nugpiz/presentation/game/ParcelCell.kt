package com.Sushefa7.Nugpiz.presentation.game

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.ui.ZoneBadge
import com.Sushefa7.Nugpiz.core.ui.spriteOf
import com.Sushefa7.Nugpiz.core.ui.zoneColor
import com.Sushefa7.Nugpiz.core.ui.zoneLetter
import com.Sushefa7.Nugpiz.domain.model.Parcel

@Composable
fun ParcelCell(
    parcel: Parcel?,
    cellSize: Float,
    gap: Float,
    selected: Boolean,
    dimmed: Boolean,
    showCode: Boolean,
    reducedMotion: Boolean,
    pulseAlpha: Float,
    onTap: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .size(cellSize.dp)
            .padding((gap / 2f).dp),
        contentAlignment = Alignment.Center
    ) {
        if (parcel == null) return@Box
        val accent = if (parcel.isPriority) AccentLilac else zoneColor(parcel.zone)
        val scale by animateFloatAsState(
            targetValue = if (selected && !reducedMotion) 1.05f else 1f,
            animationSpec = spring(dampingRatio = 0.5f, stiffness = 500f),
            label = "cell-scale"
        )
        val fade by animateFloatAsState(
            targetValue = if (dimmed) 0.5f else 1f,
            animationSpec = tween(220),
            label = "cell-fade"
        )
        val shape = RoundedCornerShape(14.dp)
        val description = stringResource(R.string.cd_parcel, zoneLetter(parcel.zone))
        Box(
            modifier = Modifier
                .fillMaxSize()
                .scale(scale)
                .alpha(fade)
                .background(
                    Brush.verticalGradient(
                        listOf(accent.copy(alpha = 0.26f), accent.copy(alpha = 0.10f))
                    ),
                    shape
                )
                .border(
                    width = if (selected) 2.5.dp else 1.5.dp,
                    color = if (selected) {
                        accent.copy(alpha = pulseAlpha)
                    } else {
                        accent.copy(alpha = 0.55f)
                    },
                    shape = shape
                )
                .clickable(onClick = onTap)
                .semantics { contentDescription = description },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(spriteOf(parcel.kind)),
                contentDescription = null,
                contentScale = ContentScale.Fit,
                modifier = Modifier.size((cellSize - gap - 20f).coerceAtLeast(18f).dp)
            )
            if (showCode) {
                ZoneBadge(
                    zone = parcel.zone,
                    size = 15,
                    modifier = Modifier
                        .align(Alignment.TopStart)
                        .padding(4.dp)
                )
            }
            if (parcel.isPriority) {
                Box(
                    modifier = Modifier
                        .align(Alignment.BottomEnd)
                        .padding(5.dp)
                        .size(8.dp)
                        .background(AccentLilac, RoundedCornerShape(4.dp))
                )
            }
        }
    }
}
