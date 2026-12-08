package com.Sushefa7.Nugpiz.presentation.missions

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.QuotaBar
import com.Sushefa7.Nugpiz.core.ui.ScreenHeader
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton
import com.Sushefa7.Nugpiz.core.ui.formatNumber
import com.Sushefa7.Nugpiz.core.ui.missionText

@Composable
fun MissionsPanel(
    onMenu: () -> Unit
) {
    val viewModel: MissionsViewModel = viewModel(factory = ServiceLocator.factory())
    val state by viewModel.state.collectAsStateWithLifecycle()
    val scrim = arrayOf(
        0f to Color(0xF20E0E13),
        0.5f to Color(0xD9111114),
        1f to Color(0xF70A0A0E)
    )
    AppBackground(scrim = scrim) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 16.dp)
        ) {
            ScreenHeader(
                title = stringResource(R.string.missions_title),
                leadingDescription = stringResource(R.string.cd_back),
                onLeading = onMenu,
                trailing = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Image(
                            painter = painterResource(R.drawable.ic_box),
                            contentDescription = null,
                            colorFilter = ColorFilter.tint(SignalAmber),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(7.dp))
                        Text(
                            text = formatNumber(state.coins),
                            style = MaterialTheme.typography.titleMedium,
                            fontSize = 16.sp,
                            color = SignalAmber
                        )
                    }
                }
            )
            Spacer(modifier = Modifier.height(12.dp))
            if (state.allClaimed) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.missions_all_done),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                }
            } else {
                Column(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    state.cards.forEach { card ->
                        MissionRow(card = card, onClaim = { viewModel.claim(card.id) })
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            SecondaryButton(
                text = stringResource(R.string.menu),
                onClick = onMenu,
                accent = AccentLilac,
                height = 56
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun MissionRow(card: MissionCard, onClaim: () -> Unit) {
    val accent = if (card.ready) SignalAmber else AccentLilac
    val claimLabel = stringResource(R.string.mission_claim)
    val claimedLabel = stringResource(R.string.mission_claimed)
    BentoTile(
        modifier = Modifier.fillMaxWidth().height(144.dp),
        accent = accent
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(9.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .background(accent.copy(alpha = 0.14f), RoundedCornerShape(11.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.ic_clipboard),
                        contentDescription = null,
                        colorFilter = ColorFilter.tint(accent),
                        modifier = Modifier.size(18.dp)
                    )
                }
                Spacer(modifier = Modifier.width(11.dp))
                Text(
                    text = missionText(card.id),
                    style = MaterialTheme.typography.bodyLarge,
                    fontSize = 13.sp,
                    color = TextPrimary,
                    modifier = Modifier.weight(1f)
                )
            }
            QuotaBar(progress = card.progress, accent = accent)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = stringResource(R.string.mission_progress, card.done, card.target),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = TextSecondary
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = stringResource(R.string.mission_reward, card.reward),
                    style = MaterialTheme.typography.labelSmall,
                    fontSize = 10.sp,
                    color = SignalAmber
                )
                Spacer(modifier = Modifier.weight(1f))
                Button(
                    onClick = onClaim,
                    enabled = card.ready,
                    shape = RoundedCornerShape(12.dp),
                    elevation = null,
                    contentPadding = androidx.compose.foundation.layout.PaddingValues(
                        horizontal = 16.dp,
                        vertical = 0.dp
                    ),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = AccentViolet,
                        contentColor = TextPrimary,
                        disabledContainerColor = SurfacePressed,
                        disabledContentColor = TextMuted
                    ),
                    modifier = Modifier
                        .height(48.dp)
                        .semantics {
                            stateDescription = if (card.ready) claimLabel else claimedLabel
                        }
                ) {
                    Text(
                        text = claimLabel,
                        style = MaterialTheme.typography.labelSmall,
                        fontSize = 11.sp
                    )
                }
            }
        }
    }
}
