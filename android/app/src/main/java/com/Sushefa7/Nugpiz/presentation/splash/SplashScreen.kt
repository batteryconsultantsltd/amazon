package com.Sushefa7.Nugpiz.presentation.splash

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue

import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.Sushefa7.Nugpiz.R
import com.Sushefa7.Nugpiz.core.di.ServiceLocator
import com.Sushefa7.Nugpiz.core.theme.AccentLilac
import com.Sushefa7.Nugpiz.core.theme.AccentViolet
import com.Sushefa7.Nugpiz.core.theme.SurfacePressed
import com.Sushefa7.Nugpiz.core.theme.TextMuted
import com.Sushefa7.Nugpiz.core.theme.TextPrimary
import com.Sushefa7.Nugpiz.core.ui.AppBackground

@Composable
fun SplashScreen(
    onFinished: () -> Unit
) {
    val viewModel: SplashViewModel = viewModel(factory = ServiceLocator.factory())
    val finished by viewModel.finished.collectAsStateWithLifecycle()
    LaunchedEffect(finished) {
        if (finished) onFinished()
    }

    SplashContent()
}

@Composable
private fun SplashContent() {
    val scrim = arrayOf(
        0f to Color(0xF20E0E13),
        0.38f to Color(0xE616141F),
        0.72f to Color(0xF20D0D12),
        1f to Color(0xFF0A0A0E)
    )
    val vignette = Brush.radialGradient(
        colorStops = arrayOf(
            0f to Color(0x00000000),
            0.55f to Color(0x730A0A0E),
            1f to Color(0xF20A0A0E)
        )
    )
    val transition = rememberInfiniteTransition(label = "splash-loop")
    val glow by transition.animateFloat(
        initialValue = 0.18f,
        targetValue = 0.36f,
        animationSpec = infiniteRepeatable(
            animation = tween(2200, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "splash-glow"
    )
    val beltOne by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "belt-one"
    )
    val beltTwo by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, delayMillis = 180, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "belt-two"
    )
    val beltThree by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1400, delayMillis = 360, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "belt-three"
    )

    AppBackground(scrim = scrim, glow = vignette) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .safeDrawingPadding()
                .padding(horizontal = 32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(0.9f))
            Box(contentAlignment = Alignment.Center) {
                Box(
                    modifier = Modifier
                        .size(230.dp)
                        .alpha(glow)
                        .background(
                            Brush.radialGradient(
                                listOf(AccentViolet, Color(0x006C5CE7))
                            ),
                            CircleShape
                        )
                )
                Box(
                    modifier = Modifier
                        .size(168.dp)
                        .background(Color(0xCC18181C), RoundedCornerShape(28.dp))
                        .border(1.dp, Color(0x1FFFFFFF), RoundedCornerShape(28.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.logo),
                        contentDescription = stringResource(R.string.cd_logo),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.size(122.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(26.dp))
            Text(
                text = stringResource(R.string.app_title),
                style = MaterialTheme.typography.displaySmall,
                fontSize = 34.sp,
                letterSpacing = 6.sp,
                color = TextPrimary,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.app_subtitle),
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 3.2.sp,
                color = AccentLilac,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(30.dp))
            ConveyorRail(beltOne, beltTwo, beltThree)
            Spacer(modifier = Modifier.height(30.dp))
            LinearProgressIndicator(
                modifier = Modifier
                    .width(180.dp)
                    .height(4.dp),
                color = AccentViolet,
                trackColor = SurfacePressed
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = stringResource(R.string.loading),
                style = MaterialTheme.typography.labelSmall,
                letterSpacing = 2.6.sp,
                color = TextMuted
            )
            Spacer(modifier = Modifier.weight(2.6f))
        }
    }
}

@Composable
private fun ConveyorRail(first: Float, second: Float, third: Float) {
    val railWidth = 220
    Box(
        modifier = Modifier
            .width(railWidth.dp)
            .height(16.dp),
        contentAlignment = Alignment.CenterStart
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(2.dp)
                .background(Color(0x1FFFFFFF), RoundedCornerShape(1.dp))
        )
        listOf(first, second, third).forEachIndexed { index, progress ->
            val travel = (railWidth - 10) * progress
            Box(
                modifier = Modifier
                    .offset(x = travel.dp)
                    .size(9.dp)
                    .alpha((1f - progress).coerceIn(0.25f, 1f))
                    .background(
                        if (index == 1) AccentLilac else AccentViolet,
                        CircleShape
                    )
            )
        }
    }
}
