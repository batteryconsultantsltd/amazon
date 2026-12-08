package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed

@Composable
fun QuotaBar(
    progress: Float,
    accent: Color,
    modifier: Modifier = Modifier,
    thickness: Int = 5
) {
    val target = progress.coerceIn(0f, 1f)
    val animated by animateFloatAsState(
        targetValue = target,
        animationSpec = tween(durationMillis = 420, easing = FastOutSlowInEasing),
        label = "quota-bar"
    )
    val shape = RoundedCornerShape(thickness.dp)
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(thickness.dp)
            .background(SurfacePressed, shape)
    ) {
        if (animated <= 0.004f) return@Box
        Box(
            modifier = Modifier
                .fillMaxWidth(animated.coerceIn(0.004f, 1f))
                .fillMaxHeight()
                .background(
                    Brush.horizontalGradient(listOf(accent.copy(alpha = 0.75f), accent)),
                    shape
                )
        )
    }
}
