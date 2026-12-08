package com.Sushefa7.Nugpiz.presentation.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.ui.formatNumber
import com.Sushefa7.Nugpiz.core.ui.zoneColor
import com.Sushefa7.Nugpiz.core.ui.zoneLetter
import androidx.compose.ui.res.stringResource

@Composable
fun RouteLine(
    state: GameUiState,
    modifier: Modifier = Modifier
) {
    val zone = state.selectionZone
    Row(
        modifier = modifier.fillMaxWidth().height(20.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (zone != null && state.selection.size >= 2) {
            Text(
                text = stringResource(
                    R.string.game_route,
                    zoneLetter(zone),
                    state.selection.size,
                    formatNumber(state.selectionPayout)
                ),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 11.sp,
                color = zoneColor(zone),
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (state.selectionLaneBonus) {
                Text(
                    text = stringResource(R.string.game_route_bonus),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = SignalAmber,
                    modifier = Modifier.padding(start = 8.dp),
                    maxLines = 1
                )
            }
        } else {
            Text(
                text = stringResource(R.string.game_hint),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 10.5.sp,
                color = TextMuted,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
