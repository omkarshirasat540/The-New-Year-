package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import coil.compose.AsyncImage
import com.example.data.KeepsakeContent
import com.example.data.TimerMood
import com.example.ui.theme.BerryRose
import com.example.ui.theme.BlushAccent
import com.example.ui.theme.ChampagneShimmer
import com.example.ui.theme.DustyLavender
import com.example.ui.theme.RoseGold
import com.example.ui.theme.WarmHoney
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

fun TimerMood.accentColor(): Color = when (this) {
    TimerMood.GOLD -> RoseGold
    TimerMood.ROSE -> BerryRose
    TimerMood.STARLIGHT -> DustyLavender
    TimerMood.AMBER -> WarmHoney
}

data class RemainingParts(
    val days: Long,
    val hours: Long,
    val minutes: Long,
    val seconds: Long,
    val isReached: Boolean,
)

fun calculateRemaining(targetMillis: Long, nowMillis: Long): RemainingParts {
    val diff = targetMillis - nowMillis
    if (diff <= 0L) {
        return RemainingParts(0L, 0L, 0L, 0L, isReached = true)
    }
    val totalSeconds = diff / 1000L
    val days = totalSeconds / 86_400L
    val hours = (totalSeconds % 86_400L) / 3_600L
    val minutes = (totalSeconds % 3_600L) / 60L
    val seconds = totalSeconds % 60L
    return RemainingParts(days, hours, minutes, seconds, isReached = false)
}

fun formatTargetDateTime(epochMillis: Long): String {
    val fmt = SimpleDateFormat("EEE, MMM d, yyyy • h:mm a 'IST'", Locale.ENGLISH).apply {
        timeZone = KeepsakeContent.INDIA_TIME_ZONE
    }
    return fmt.format(Date(epochMillis))
}

fun formatTargetDateOnly(epochMillis: Long): String {
    val fmt = SimpleDateFormat("MMM d, yyyy", Locale.ENGLISH).apply {
        timeZone = KeepsakeContent.INDIA_TIME_ZONE
    }
    return fmt.format(Date(epochMillis))
}

fun formatTargetTimeOnly(epochMillis: Long): String {
    val fmt = SimpleDateFormat("h:mm a 'IST'", Locale.ENGLISH).apply {
        timeZone = KeepsakeContent.INDIA_TIME_ZONE
    }
    return fmt.format(Date(epochMillis))
}

fun formatCurrentIstClock(nowMillis: Long): String {
    val fmt = SimpleDateFormat("h:mm:ss a 'IST'", Locale.ENGLISH).apply {
        timeZone = KeepsakeContent.INDIA_TIME_ZONE
    }
    return fmt.format(Date(nowMillis))
}

@Composable
fun AsyncArtwork(
    @DrawableRes resId: Int,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    contentScale: ContentScale = ContentScale.Crop,
) {
    val previewPainter = if (LocalInspectionMode.current) {
        painterResource(resId)
    } else {
        null
    }
    AsyncImage(
        model = resId,
        contentDescription = contentDescription,
        placeholder = previewPainter,
        error = previewPainter,
        modifier = modifier,
        contentScale = contentScale,
    )
}

private data class PetalSeed(
    val xFraction: Float,
    val yFraction: Float,
    val radius: Float,
    val phaseOffset: Float,
    val kind: Int,
)

@Composable
fun AmbientStarfield(modifier: Modifier = Modifier) {
    val seeds = remember {
        val rng = Random(2027)
        List(30) { idx ->
            PetalSeed(
                xFraction = rng.nextFloat(),
                yFraction = rng.nextFloat(),
                radius = 3.0f + rng.nextFloat() * 4.5f,
                phaseOffset = rng.nextFloat() * 2f * PI.toFloat(),
                kind = idx % 3,
            )
        }
    }
    val infiniteTransition = rememberInfiniteTransition(label = "petals")
    val phase by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = (2f * PI).toFloat(),
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 6500, easing = LinearEasing),
            repeatMode = RepeatMode.Restart,
        ),
        label = "petal_phase",
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height
        seeds.forEach { seed ->
            val twinkle = 0.16f + 0.34f * ((sin(phase + seed.phaseOffset) + 1f) / 2f)
            val driftX = sin(phase + seed.phaseOffset) * 10f
            val driftY = cos(phase * 0.5f + seed.phaseOffset) * 8f
            val center = Offset(seed.xFraction * w + driftX, seed.yFraction * h + driftY)
            when (seed.kind) {
                0 -> {
                    val r = seed.radius * 1.15f
                    val heart = Path().apply {
                        moveTo(center.x, center.y + r * 0.8f)
                        cubicTo(center.x - r * 1.25f, center.y - r * 0.1f, center.x - r * 0.65f, center.y - r * 1.2f, center.x, center.y - r * 0.4f)
                        cubicTo(center.x + r * 0.65f, center.y - r * 1.2f, center.x + r * 1.25f, center.y - r * 0.1f, center.x, center.y + r * 0.8f)
                        close()
                    }
                    drawPath(path = heart, color = BlushAccent.copy(alpha = twinkle * 0.72f))
                }
                1 -> {
                    drawCircle(
                        color = ChampagneShimmer.copy(alpha = twinkle * 0.5f),
                        radius = seed.radius * 2.1f,
                        center = center,
                    )
                    drawCircle(
                        color = ChampagneShimmer.copy(alpha = twinkle * 0.85f),
                        radius = seed.radius * 0.7f,
                        center = center,
                    )
                }
                else -> {
                    drawCircle(
                        color = DustyLavender.copy(alpha = twinkle * 0.36f),
                        radius = seed.radius * 1.4f,
                        center = center,
                    )
                }
            }
        }
    }
}

private data class BurstParticle(
    val angle: Float,
    val speed: Float,
    val radius: Float,
    val color: Color,
    val isHeart: Boolean,
)

@Composable
fun SparkleBurstOverlay(
    triggerToken: Int,
    modifier: Modifier = Modifier,
) {
    if (triggerToken <= 0) return

    val progress = remember(triggerToken) { Animatable(0f) }
    val particles = remember(triggerToken) {
        val rng = Random(triggerToken * 997 + 42)
        val palette = listOf(BerryRose, BlushAccent, ChampagneShimmer, RoseGold, DustyLavender)
        List(34) { idx ->
            BurstParticle(
                angle = (idx / 34f) * (2f * PI).toFloat() + (rng.nextFloat() - 0.5f) * 0.22f,
                speed = 0.45f + rng.nextFloat() * 0.9f,
                radius = 4.5f + rng.nextFloat() * 6.5f,
                color = palette[rng.nextInt(palette.size)],
                isHeart = idx % 3 == 0,
            )
        }
    }

    LaunchedEffect(triggerToken) {
        progress.snapTo(0f)
        progress.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 1280, easing = LinearEasing),
        )
    }

    if (progress.value >= 1f) return

    Canvas(modifier = modifier.fillMaxSize()) {
        val t = progress.value
        val eased = 1f - (1f - t) * (1f - t)
        val origin = Offset(size.width * 0.5f, size.height * 0.42f)
        val maxDist = size.minDimension * 0.58f
        val alpha = (1f - t).coerceIn(0f, 1f)

        particles.forEach { p ->
            val dist = maxDist * p.speed * eased
            val gravity = t * t * size.height * 0.14f
            val cx = origin.x + cos(p.angle) * dist
            val cy = origin.y + sin(p.angle) * dist + gravity
            val drawColor = p.color.copy(alpha = alpha)

            if (p.isHeart) {
                val r = p.radius * 1.45f
                val path = Path().apply {
                    moveTo(cx, cy + r * 0.85f)
                    cubicTo(cx - r * 1.4f, cy - r * 0.1f, cx - r * 0.7f, cy - r * 1.3f, cx, cy - r * 0.45f)
                    cubicTo(cx + r * 0.7f, cy - r * 1.3f, cx + r * 1.4f, cy - r * 0.1f, cx, cy + r * 0.85f)
                    close()
                }
                drawPath(path = path, color = drawColor)
            } else {
                drawCircle(color = drawColor, radius = p.radius, center = Offset(cx, cy))
            }
        }
    }
}
