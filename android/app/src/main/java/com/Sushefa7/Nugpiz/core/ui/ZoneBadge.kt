package com.Sushefa7.Nugpiz.core.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.DeepVoid
import com.Sushefa7.Nugpiz.core.theme.ZoneEast
import com.Sushefa7.Nugpiz.core.theme.ZoneNorth
import com.Sushefa7.Nugpiz.core.theme.ZoneSouth
import com.Sushefa7.Nugpiz.core.theme.ZoneWest
import com.Sushefa7.Nugpiz.domain.model.ParcelKind
import com.Sushefa7.Nugpiz.domain.model.Zone

fun zoneColor(zone: Zone): Color = when (zone) {
    Zone.NORTH -> ZoneNorth
    Zone.EAST -> ZoneEast
    Zone.SOUTH -> ZoneSouth
    Zone.WEST -> ZoneWest
}

fun spriteOf(kind: ParcelKind): Int = when (kind) {
    ParcelKind.STANDARD -> R.drawable.sprite_1
    ParcelKind.TALL -> R.drawable.sprite_2
    ParcelKind.ENVELOPE -> R.drawable.sprite_3
    ParcelKind.PRIORITY -> R.drawable.sprite_4
    ParcelKind.HEAVY -> R.drawable.sprite_5
}

@Composable
fun zoneLetter(zone: Zone): String = stringResource(
    when (zone) {
        Zone.NORTH -> R.string.zone_a
        Zone.EAST -> R.string.zone_b
        Zone.SOUTH -> R.string.zone_c
        Zone.WEST -> R.string.zone_d
    }
)

@Composable
fun zoneName(zone: Zone): String = stringResource(
    when (zone) {
        Zone.NORTH -> R.string.zone_north
        Zone.EAST -> R.string.zone_east
        Zone.SOUTH -> R.string.zone_south
        Zone.WEST -> R.string.zone_west
    }
)

@Composable
fun ZoneBadge(
    zone: Zone,
    modifier: Modifier = Modifier,
    size: Int = 16
) {
    Box(
        modifier = modifier
            .size(size.dp)
            .background(zoneColor(zone), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = zoneLetter(zone),
            style = MaterialTheme.typography.labelSmall,
            fontSize = (size * 0.58f).sp,
            letterSpacing = 0.sp,
            color = DeepVoid
        )
    }
}
