package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.core.theme.HairlineStrong
import com.Sushefa7.Nugpiz.core.theme.TextPrimary

@Composable
fun IconBadge(
    iconRes: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    size: Int = 48,
    iconSize: Int = 24,
    accent: Color = TextPrimary,
    tintIcon: Boolean = true,
    onClick: (() -> Unit)? = null
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && onClick != null) 0.92f else 1f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 900f),
        label = "badge-press"
    )
    val clickModifier = if (onClick != null) {
        Modifier.clickable(
            interactionSource = interaction,
            indication = ripple(bounded = false, color = accent),
            onClick = onClick
        )
    } else {
        Modifier
    }
    Box(
        modifier = modifier
            .size(size.dp)
            .scale(scale)
            .background(
                Brush.verticalGradient(listOf(Color(0xE62A2A33), Color(0xE616161B))),
                CircleShape
            )
            .border(BorderStroke(1.dp, HairlineStrong), CircleShape)
            .then(clickModifier),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(iconRes),
            contentDescription = contentDescription,
            colorFilter = if (tintIcon) ColorFilter.tint(accent) else null,
            modifier = Modifier.size(iconSize.dp)
        )
    }
}
