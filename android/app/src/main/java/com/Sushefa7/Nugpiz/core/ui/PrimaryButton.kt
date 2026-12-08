package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.foundation.Image
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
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
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.AccentVioletLight
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary

@Composable
fun PrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    iconRes: Int? = null,
    enabled: Boolean = true,
    height: Int = 72,
    fontSize: Int = 22,
    accentStart: Color = AccentViolet,
    accentEnd: Color = AccentVioletLight,
    disabledLabel: String? = null
) {
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed && enabled) 0.96f else 1f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 900f),
        label = "primary-press"
    )
    val shape = RoundedCornerShape(20.dp)
    val semanticsModifier = if (!enabled && disabledLabel != null) {
        Modifier.semantics { stateDescription = disabledLabel }
    } else {
        Modifier
    }
    Button(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interaction,
        shape = shape,
        elevation = null,
        contentPadding = ButtonDefaults.ContentPadding,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = TextPrimary,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = TextMuted
        ),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .height(height.dp)
            .scale(scale)
            .then(
                if (enabled) {
                    Modifier.shadow(
                        elevation = 16.dp,
                        shape = shape,
                        ambientColor = accentStart,
                        spotColor = accentStart
                    )
                } else {
                    Modifier
                }
            )
            .background(
                brush = if (enabled) {
                    Brush.horizontalGradient(listOf(accentStart, accentEnd))
                } else {
                    Brush.horizontalGradient(listOf(SurfacePressed, SurfacePressed))
                },
                shape = shape
            )
            .border(
                width = 1.dp,
                color = if (enabled) Color(0x33FFFFFF) else Color(0x14FFFFFF),
                shape = shape
            )
            .then(semanticsModifier)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            if (iconRes != null) {
                Image(
                    painter = painterResource(iconRes),
                    contentDescription = null,
                    colorFilter = ColorFilter.tint(if (enabled) TextPrimary else TextMuted),
                    modifier = Modifier.size(26.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            Text(
                text = text,
                style = MaterialTheme.typography.headlineMedium,
                fontSize = fontSize.sp,
                color = if (enabled) TextPrimary else TextMuted
            )
        }
    }
}
