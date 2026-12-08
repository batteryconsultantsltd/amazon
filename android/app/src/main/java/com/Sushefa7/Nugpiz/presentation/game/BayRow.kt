package com.Sushefa7.Nugpiz.presentation.game

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.ui.ZoneBadge
import com.Sushefa7.Nugpiz.core.ui.zoneColor
import com.Sushefa7.Nugpiz.core.ui.zoneName
import com.Sushefa7.Nugpiz.domain.model.Zone

@Composable
fun BayRow(
    bays: List<BayState>,
    highlighted: Zone?,
    modifier: Modifier = Modifier
) {
    if (bays.isEmpty()) return
    Row(
        modifier = modifier.fillMaxWidth().height(82.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        bays.forEach { bay ->
            BayCard(bay = bay, active = bay.zone == highlighted)
        }
    }
}

@Composable
private fun RowScope.BayCard(bay: BayState, active: Boolean) {
    val accent = zoneColor(bay.zone)
    val lift by animateFloatAsState(
        targetValue = if (active) -4f else 0f,
        animationSpec = spring(dampingRatio = 0.6f, stiffness = 700f),
        label = "bay-lift"
    )
    Surface(
        modifier = Modifier
            .weight(1f)
            .fillMaxHeight()
            .offset(y = lift.dp),
        shape = RoundedCornerShape(16.dp),
        color = Color(0xCC1F1F24),
        border = BorderStroke(1.5.dp, accent.copy(alpha = if (active) 1f else 0.42f))
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.verticalGradient(
                        listOf(accent.copy(alpha = if (active) 0.22f else 0.08f), Color(0x00000000))
                    )
                )
                .padding(horizontal = 8.dp, vertical = 9.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ZoneBadge(zone = bay.zone, size = 18)
            Text(
                text = zoneName(bay.zone),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                letterSpacing = 1.2.sp,
                color = TextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = stringResource(R.string.bay_loaded, bay.loaded, bay.target),
                style = MaterialTheme.typography.titleMedium,
                fontSize = 14.sp,
                color = accent,
                maxLines = 1
            )
        }
    }
}
