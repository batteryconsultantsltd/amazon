package com.Sushefa7.Nugpiz.presentation.collection

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.ScreenHeader
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton
import com.Sushefa7.Nugpiz.core.ui.spriteOf
import com.Sushefa7.Nugpiz.core.ui.stickerHint
import com.Sushefa7.Nugpiz.core.ui.stickerName

@Composable
fun CollectionPanel(
    onMenu: () -> Unit
) {
    val viewModel: CollectionViewModel = viewModel(factory = ServiceLocator.factory())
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
                title = stringResource(R.string.collection_title),
                leadingDescription = stringResource(R.string.cd_back),
                onLeading = onMenu
            )
            Spacer(modifier = Modifier.height(10.dp))
            BentoTile(modifier = Modifier.fillMaxWidth().height(58.dp)) {
                Text(
                    text = stringResource(R.string.collection_counter, state.owned, state.total),
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 15.sp,
                    color = SignalAmber,
                    modifier = Modifier.align(Alignment.Center)
                )
            }
            Spacer(modifier = Modifier.height(12.dp))
            if (state.owned == 0) {
                Box(
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = stringResource(R.string.collection_empty),
                        style = MaterialTheme.typography.bodyLarge,
                        color = TextMuted,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 24.dp)
                    )
                }
            } else {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.fillMaxWidth().weight(1f),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(state.slots) { slot ->
                        StickerCard(slot)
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
private fun StickerCard(slot: StickerSlot) {
    val accent = if (slot.unlocked) SignalAmber else TextMuted
    BentoTile(
        modifier = Modifier.fillMaxWidth().height(142.dp),
        accent = accent
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(7.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(accent.copy(alpha = 0.12f), RoundedCornerShape(16.dp)),
                contentAlignment = Alignment.Center
            ) {
                if (slot.unlocked) {
                    Image(
                        painter = painterResource(spriteOf(slot.kind)),
                        contentDescription = stringResource(
                            R.string.cd_sticker,
                            stickerName(slot.id)
                        ),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(42.dp)
                    )
                } else {
                    Image(
                        painter = painterResource(R.drawable.ic_help),
                        contentDescription = stringResource(R.string.cd_locked),
                        colorFilter = ColorFilter.tint(TextMuted),
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
            Text(
                text = stickerName(slot.id),
                style = MaterialTheme.typography.labelSmall,
                fontSize = 9.sp,
                letterSpacing = 0.8.sp,
                color = if (slot.unlocked) TextPrimary else TextMuted,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = stickerHint(slot.id),
                style = MaterialTheme.typography.bodyMedium,
                fontSize = 8.5.sp,
                lineHeight = 11.sp,
                color = TextMuted,
                textAlign = TextAlign.Center,
                maxLines = 3,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}
