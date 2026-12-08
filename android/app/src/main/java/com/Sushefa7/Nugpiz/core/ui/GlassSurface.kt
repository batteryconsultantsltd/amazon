package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.Sushefa7.Nugpiz.core.theme.HairlineBorder

@Composable
fun GlassSurface(
    modifier: Modifier = Modifier,
    radius: Int = 18,
    fill: Color = Color(0xE61F1F24),
    border: Color = HairlineBorder,
    borderWidth: Int = 1,
    elevation: Int = 8,
    content: @Composable BoxScope.() -> Unit
) {
    val shape = RoundedCornerShape(radius.dp)
    Surface(
        modifier = modifier.shadow(elevation.dp, shape, clip = false),
        shape = shape,
        color = fill,
        border = BorderStroke(borderWidth.dp, border)
    ) {
        Box(content = content)
    }
}
