package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.core.theme.HairlineBorder
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary

@Composable
fun BentoTile(
    modifier: Modifier = Modifier,
    title: String? = null,
    caption: String? = null,
    iconRes: Int? = null,
    accent: Color = TextPrimary,
    onClick: (() -> Unit)? = null,
    contentPadding: Int = 14,
    content: (@Composable BoxScope.() -> Unit)? = null
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && onClick != null) 0.97f else 1f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 900f),
        label = "tile-press"
    )
    val shape = RoundedCornerShape(18.dp)
    val clickModifier = if (onClick != null) {
        Modifier.clickable(
            interactionSource = interaction,
            indication = ripple(color = accent),
            onClick = onClick
        )
    } else {
        Modifier
    }
    Surface(
        modifier = modifier
            .scale(scale)
            .shadow(8.dp, shape, clip = false)
            .then(clickModifier),
        shape = shape,
        color = if (onClick != null) Color(0xF21F1F24) else Color(0xD91F1F24),
        border = BorderStroke(1.dp, HairlineBorder)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(
                        Brush.verticalGradient(listOf(Color(0x12FFFFFF), Color(0x00FFFFFF)))
                    )
            )
            if (content != null) {
                content()
            } else {
                Column(
                    modifier = Modifier
                        .align(Alignment.CenterStart)
                        .fillMaxWidth()
                        .padding(contentPadding.dp),
                    verticalArrangement = Arrangement.spacedBy(7.dp)
                ) {
                    if (iconRes != null) {
                        Box(
                            modifier = Modifier
                                .size(38.dp)
                                .background(accent.copy(alpha = 0.14f), RoundedCornerShape(12.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Image(
                                painter = painterResource(iconRes),
                                contentDescription = null,
                                colorFilter = ColorFilter.tint(accent),
                                modifier = Modifier.size(21.dp)
                            )
                        }
                    }
                    if (title != null) {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.titleMedium,
                            color = TextPrimary
                        )
                    }
                    if (caption != null) {
                        Text(
                            text = caption,
                            style = MaterialTheme.typography.labelSmall,
                            color = TextMuted
                        )
                    }
                }
            }
        }
    }
}
