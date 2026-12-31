package com.example.ui.components

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.R
import com.example.ui.theme.BerryRose
import com.example.ui.theme.BlushAccent
import com.example.ui.theme.CaveatFontFamily
import com.example.ui.theme.ChampagneShimmer
import com.example.ui.theme.CocoaPlum
import com.example.ui.theme.DustyLavender
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.PetalBorder
import com.example.ui.theme.RoseGold
import com.example.ui.theme.SoftMauve
import com.example.ui.theme.SoftPetalPink
import com.example.ui.theme.WarmHoney
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

private data class FireworkSpark(
    val originX: Float,
    val originY: Float,
    val angle: Float,
    val speed: Float,
    val size: Float,
    val color: Color,
    val delayFraction: Float,
    val isHeart: Boolean,
)

@Composable
fun CelebrationModal(
    yearNumber: Int,
    burstToken: Int,
    onMoreFireworks: () -> Unit,
    onDismiss: () -> Unit,
) {
    val anim = remember(burstToken) { Animatable(0f) }
    val sparks = remember(burstToken) {
        val rng = Random(burstToken * 1337 + 19)
        val palette = listOf(BerryRose, BlushAccent, ChampagneShimmer, RoseGold, DustyLavender, WarmHoney)
        val centers = listOf(
            0.25f to 0.22f,
            0.78f to 0.25f,
            0.50f to 0.16f,
            0.22f to 0.62f,
            0.80f to 0.60f,
        )
        buildList {
            centers.forEachIndexed { cIdx, (ox, oy) ->
                val delay = cIdx * 0.11f
                repeat(20) { sIdx ->
                    add(
                        FireworkSpark(
                            originX = ox,
                            originY = oy,
                            angle = (sIdx / 20f) * (2f * PI).toFloat() + rng.nextFloat() * 0.2f,
                            speed = 0.16f + rng.nextFloat() * 0.22f,
                            size = 4f + rng.nextFloat() * 5.8f,
                            color = palette[rng.nextInt(palette.size)],
                            delayFraction = delay,
                            isHeart = sIdx % 4 == 0,
                        )
                    )
                }
            }
        }
    }

    LaunchedEffect(burstToken) {
        anim.snapTo(0f)
        anim.animateTo(
            targetValue = 1f,
            animationSpec = tween(durationMillis = 2600, easing = LinearEasing),
        )
    }

    val badgeScale by animateFloatAsState(
        targetValue = if (anim.value > 0.04f) 1f else 0.7f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMediumLow),
        label = "celebration_badge_scale",
    )

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color(0xF5FFF1F5),
                            Color(0xF7FCE3EC),
                            Color(0xF5FDF2E9),
                        )
                    )
                ),
            contentAlignment = Alignment.Center,
        ) {
            AmbientStarfield()

            Canvas(modifier = Modifier.fillMaxSize()) {
                val progress = anim.value
                sparks.forEach { spark ->
                    val localT = ((progress - spark.delayFraction) / 0.58f).coerceIn(0f, 1f)
                    if (localT > 0f && localT < 1f) {
                        val eased = 1f - (1f - localT) * (1f - localT)
                        val dist = size.minDimension * spark.speed * eased
                        val cx = size.width * spark.originX + cos(spark.angle) * dist
                        val cy = size.height * spark.originY + sin(spark.angle) * dist + localT * localT * 60f
                        val alpha = (1f - localT).coerceIn(0f, 1f)
                        val col = spark.color.copy(alpha = alpha)

                        if (spark.isHeart) {
                            val r = spark.size * 1.4f
                            val path = Path().apply {
                                moveTo(cx, cy + r * 0.8f)
                                cubicTo(cx - r * 1.3f, cy - r * 0.1f, cx - r * 0.6f, cy - r * 1.2f, cx, cy - r * 0.4f)
                                cubicTo(cx + r * 0.6f, cy - r * 1.2f, cx + r * 1.3f, cy - r * 0.1f, cx, cy + r * 0.8f)
                                close()
                            }
                            drawPath(path = path, color = col)
                        } else {
                            drawCircle(color = col, radius = spark.size, center = Offset(cx, cy))
                            drawCircle(color = spark.color.copy(alpha = alpha * 0.25f), radius = spark.size * 2.2f, center = Offset(cx, cy))
                        }
                    }
                }
            }

            IconButton(
                onClick = onDismiss,
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(top = 48.dp, end = 20.dp)
                    .testTag("celebration_close_icon"),
            ) {
                Surface(
                    shape = CircleShape,
                    color = PearlWhite.copy(alpha = 0.9f),
                    border = BorderStroke(1.dp, PetalBorder),
                    modifier = Modifier.size(40.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Close,
                            contentDescription = stringResource(R.string.celebration_close),
                            tint = CocoaPlum,
                            modifier = Modifier.size(20.dp),
                        )
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .widthIn(max = 460.dp)
                    .scale(badgeScale),
                shape = RoundedCornerShape(34.dp),
                color = PearlWhite.copy(alpha = 0.96f),
                border = BorderStroke(1.5.dp, PetalBorder),
                shadowElevation = 14.dp,
            ) {
                Column(
                    modifier = Modifier.padding(horizontal = 28.dp, vertical = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Surface(
                        shape = CircleShape,
                        color = SoftPetalPink,
                        border = BorderStroke(1.dp, BlushAccent.copy(alpha = 0.45f)),
                        modifier = Modifier.size(66.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = Icons.Rounded.Favorite,
                                contentDescription = null,
                                tint = BerryRose,
                                modifier = Modifier.size(30.dp),
                            )
                        }
                    }
                    Spacer(Modifier.height(18.dp))
                    Text(
                        text = "$yearNumber CHEERS",
                        style = MaterialTheme.typography.labelMedium,
                        color = RoseGold,
                        letterSpacing = 2.4.sp,
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        text = stringResource(R.string.celebration_title),
                        style = MaterialTheme.typography.displayMedium,
                        color = CocoaPlum,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = stringResource(R.string.celebration_body),
                        style = MaterialTheme.typography.bodyLarge,
                        color = SoftMauve,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "— always & forever yours",
                        fontFamily = CaveatFontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 26.sp,
                        color = BerryRose,
                        textAlign = TextAlign.Center,
                    )
                    Spacer(Modifier.height(24.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                    ) {
                        OutlinedButton(
                            onClick = onMoreFireworks,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("celebration_more_sparkles_button"),
                            border = BorderStroke(1.dp, BerryRose.copy(alpha = 0.5f)),
                            colors = ButtonDefaults.outlinedButtonColors(contentColor = BerryRose),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.size(6.dp))
                            Text(
                                text = stringResource(R.string.celebration_more_fireworks),
                                maxLines = 1,
                                fontSize = 13.sp,
                            )
                        }
                        Button(
                            onClick = onDismiss,
                            modifier = Modifier
                                .weight(1f)
                                .height(50.dp)
                                .testTag("celebration_done_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BerryRose,
                                contentColor = Color.White,
                            ),
                        ) {
                            Text(
                                text = stringResource(R.string.celebration_close),
                                maxLines = 1,
                                fontSize = 13.sp,
                            )
                        }
                    }
                }
            }
        }
    }
}
