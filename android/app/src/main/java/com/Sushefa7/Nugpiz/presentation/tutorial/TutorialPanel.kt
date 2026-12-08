package com.Sushefa7.Nugpiz.presentation.tutorial

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.SignalAmber
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.theme.TextSecondary
import com.Sushefa7.Nugpiz.core.theme.ZoneEast
import com.Sushefa7.Nugpiz.core.theme.ZoneNorth
import com.Sushefa7.Nugpiz.core.ui.AppBackground
import com.Sushefa7.Nugpiz.core.ui.BentoTile
import com.Sushefa7.Nugpiz.core.ui.PrimaryButton
import com.Sushefa7.Nugpiz.core.ui.ScreenHeader
import com.Sushefa7.Nugpiz.core.ui.SecondaryButton

private const val STEP_COUNT = 4

@Composable
fun TutorialPanel(
    onMenu: () -> Unit
) {
    var step by rememberSaveable { mutableIntStateOf(0) }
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
                title = stringResource(R.string.tutorial_title),
                leadingDescription = stringResource(R.string.cd_back),
                onLeading = onMenu
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center
            ) {
                for (index in 0 until STEP_COUNT) {
                    Box(
                        modifier = Modifier
                            .padding(horizontal = 4.dp)
                            .size(if (index == step) 10.dp else 8.dp)
                            .background(
                                if (index == step) AccentViolet else SurfacePressed,
                                CircleShape
                            )
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.tutorial_step, step + 1, STEP_COUNT),
                style = MaterialTheme.typography.labelSmall,
                color = AccentLilac,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))
            AnimatedContent(
                targetState = step,
                transitionSpec = { fadeIn(tween(220)) togetherWith fadeOut(tween(180)) },
                label = "tutorial-step",
                modifier = Modifier.fillMaxWidth().weight(1f)
            ) { current ->
                StepCard(current)
            }
            Spacer(modifier = Modifier.height(14.dp))
            if (step < STEP_COUNT - 1) {
                PrimaryButton(
                    text = stringResource(R.string.next),
                    onClick = { step += 1 },
                    height = 72,
                    fontSize = 20
                )
            } else {
                PrimaryButton(
                    text = stringResource(R.string.menu),
                    onClick = onMenu,
                    height = 72,
                    fontSize = 20
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryButton(
                text = stringResource(R.string.back),
                onClick = { if (step > 0) step -= 1 else onMenu() },
                height = 52
            )
            Spacer(modifier = Modifier.height(12.dp))
        }
    }
}

@Composable
private fun StepCard(step: Int) {
    val titleRes = when (step) {
        0 -> R.string.tutorial_one_title
        1 -> R.string.tutorial_two_title
        2 -> R.string.tutorial_three_title
        else -> R.string.tutorial_four_title
    }
    val bodyRes = when (step) {
        0 -> R.string.tutorial_one_body
        1 -> R.string.tutorial_two_body
        2 -> R.string.tutorial_three_body
        else -> R.string.tutorial_four_body
    }
    val spriteRes = when (step) {
        0 -> R.drawable.sprite_1
        1 -> R.drawable.sprite_3
        2 -> R.drawable.sprite_5
        else -> R.drawable.sprite_2
    }
    BentoTile(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .align(Alignment.Center)
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(132.dp)
                    .background(
                        Brush.radialGradient(
                            listOf(AccentViolet.copy(alpha = 0.26f), Color(0x00000000))
                        ),
                        RoundedCornerShape(26.dp)
                    )
                    .border(1.dp, Color(0x1FFFFFFF), RoundedCornerShape(26.dp)),
                contentAlignment = Alignment.Center
            ) {
                Image(
                    painter = painterResource(spriteRes),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                    modifier = Modifier.size(92.dp)
                )
                if (step == 0) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomEnd)
                            .padding(10.dp)
                            .size(18.dp)
                            .background(ZoneNorth, CircleShape)
                    )
                }
                if (step == 1) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.BottomCenter)
                            .padding(bottom = 10.dp)
                            .width(72.dp)
                            .height(5.dp)
                            .background(ZoneEast, RoundedCornerShape(3.dp))
                    )
                }
                if (step == 3) {
                    Row(
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(10.dp),
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        for (pip in 0 until 3) {
                            Box(
                                modifier = Modifier
                                    .size(10.dp)
                                    .background(
                                        if (pip == 0) SignalAmber else SurfacePressed,
                                        CircleShape
                                    )
                            )
                        }
                    }
                }
            }
            Text(
                text = stringResource(titleRes),
                style = MaterialTheme.typography.headlineMedium,
                fontSize = 20.sp,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Text(
                text = stringResource(bodyRes),
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
                textAlign = TextAlign.Center
            )
        }
    }
}
