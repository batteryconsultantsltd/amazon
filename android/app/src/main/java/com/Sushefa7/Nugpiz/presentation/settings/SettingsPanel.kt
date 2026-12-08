package com.Sushefa7.Nugpiz.presentation.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.DangerRose
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.ScreenHeader
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton
import com.Sushefa7.Nugpiz.presentation.dialog.ConfirmResetDialog

@Composable
fun SettingsPanel(
    onMenu: () -> Unit
) {
    val viewModel: SettingsViewModel = viewModel(factory = ServiceLocator.factory())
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
                title = stringResource(R.string.settings_title),
                leadingDescription = stringResource(R.string.cd_back),
                onLeading = onMenu
            )
            Spacer(modifier = Modifier.height(12.dp))
            Column(
                modifier = Modifier.fillMaxWidth().weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SwitchRow(
                    title = stringResource(R.string.setting_zone_codes),
                    hint = stringResource(R.string.setting_zone_codes_hint),
                    checked = state.zoneCodes,
                    onToggle = viewModel::toggleZoneCodes
                )
                ShiftRow(
                    extended = state.extendedShift,
                    onSelect = viewModel::setExtendedShift
                )
                SwitchRow(
                    title = stringResource(R.string.setting_reduced_motion),
                    hint = stringResource(R.string.setting_reduced_motion_hint),
                    checked = state.reducedMotion,
                    onToggle = viewModel::toggleReducedMotion
                )
                BentoTile(
                    modifier = Modifier.fillMaxWidth().height(104.dp),
                    accent = DangerRose
                ) {
                    Column(
                        modifier = Modifier
                            .align(Alignment.Center)
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text(
                            text = stringResource(R.string.setting_reset_hint),
                            style = MaterialTheme.typography.bodyMedium,
                            color = TextMuted
                        )
                        SecondaryButton(
                            text = stringResource(R.string.setting_reset),
                            onClick = viewModel::askReset,
                            accent = DangerRose,
                            height = 48
                        )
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

    if (state.confirmingReset) {
        ConfirmResetDialog(
            onConfirm = viewModel::confirmReset,
            onDismiss = viewModel::dismissReset
        )
    }
}

@Composable
private fun SwitchRow(
    title: String,
    hint: String,
    checked: Boolean,
    onToggle: () -> Unit
) {
    val onLabel = stringResource(R.string.state_on)
    val offLabel = stringResource(R.string.state_off)
    BentoTile(
        modifier = Modifier.fillMaxWidth().height(104.dp),
        accent = AccentLilac,
        onClick = onToggle
    ) {
        Row(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    fontSize = 15.sp,
                    color = TextPrimary
                )
                Spacer(modifier = Modifier.height(5.dp))
                Text(
                    text = hint,
                    style = MaterialTheme.typography.bodyMedium,
                    fontSize = 11.5.sp,
                    color = TextMuted
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Switch(
                checked = checked,
                onCheckedChange = { onToggle() },
                colors = SwitchDefaults.colors(
                    checkedThumbColor = TextPrimary,
                    checkedTrackColor = AccentViolet,
                    uncheckedThumbColor = TextMuted,
                    uncheckedTrackColor = SurfacePressed
                ),
                modifier = Modifier.semantics {
                    stateDescription = if (checked) onLabel else offLabel
                }
            )
        }
    }
}

@Composable
private fun ShiftRow(
    extended: Boolean,
    onSelect: (Boolean) -> Unit
) {
    BentoTile(
        modifier = Modifier.fillMaxWidth().height(110.dp),
        accent = AccentViolet
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = stringResource(R.string.setting_shift_length),
                style = MaterialTheme.typography.titleMedium,
                fontSize = 15.sp,
                color = TextPrimary
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                SegmentChip(
                    label = stringResource(R.string.setting_shift_standard),
                    active = !extended,
                    onClick = { onSelect(false) },
                    modifier = Modifier.weight(1f)
                )
                SegmentChip(
                    label = stringResource(R.string.setting_shift_extended),
                    active = extended,
                    onClick = { onSelect(true) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun SegmentChip(
    label: String,
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(12.dp)
    Box(
        modifier = modifier
            .height(48.dp)
            .background(
                if (active) AccentViolet.copy(alpha = 0.26f) else Color(0x80141418),
                shape
            )
            .border(
                1.dp,
                if (active) AccentViolet else SurfacePressed,
                shape
            )
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            fontSize = 10.sp,
            color = if (active) TextPrimary else TextSecondary
        )
    }
}
