package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.PromiseItem
import com.example.ui.theme.BerryRose
import com.example.ui.theme.BlushAccent
import com.example.ui.theme.CaveatFontFamily
import com.example.ui.theme.ChampagneShimmer
import com.example.ui.theme.CocoaPlum
import com.example.ui.theme.DustyLavender
import com.example.ui.theme.InkPlum
import com.example.ui.theme.MutedRose
import com.example.ui.theme.ParchmentCream
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.PetalBorder
import com.example.ui.theme.RoseGold
import com.example.ui.theme.RoseMistSurface
import com.example.ui.theme.SoftMauve
import com.example.ui.theme.SoftPetalPink
import com.example.ui.theme.WaxGold
import com.example.ui.theme.WaxRose
import com.example.viewmodel.KeepsakeUiState
import kotlinx.coroutines.delay

@Composable
fun PromisesScreen(
    uiState: KeepsakeUiState,
    onPickNote: () -> Unit,
    onPulseMeter: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item(key = "jar_header") {
                Column {
                    Text(
                        text = stringResource(R.string.jar_header_title),
                        style = MaterialTheme.typography.displayMedium,
                        color = CocoaPlum,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.jar_header_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftMauve,
                    )
                }
            }

            item(key = "joy_jar_card") {
                JoyJarInteractiveCard(
                    noteLabel = uiState.currentJoyNote?.label,
                    noteMessage = uiState.currentJoyNote?.message,
                    drawnCount = uiState.drawnJoyCount,
                    onPickNote = {
                        haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                        onPickNote()
                    },
                )
            }

            item(key = "pilya_meter_card") {
                PilyaHeightVsHeartCard(
                    pulseGeneration = uiState.heartPulseGeneration,
                    onTapMeasure = {
                        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                        onPulseMeter()
                    },
                )
            }

            item(key = "promises_header") {
                Column {
                    Text(
                        text = stringResource(R.string.promises_section_title),
                        style = MaterialTheme.typography.headlineMedium,
                        color = CocoaPlum,
                    )
                    Text(
                        text = stringResource(R.string.promises_section_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedRose,
                    )
                }
            }

            items(items = uiState.promises, key = { it.id }) { promise ->
                PromiseCard(promise = promise)
            }

            item(key = "promises_footer") {
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun JoyJarInteractiveCard(
    noteLabel: String?,
    noteMessage: String?,
    drawnCount: Int,
    onPickNote: () -> Unit,
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = PearlWhite,
        border = BorderStroke(1.dp, PetalBorder),
        shadowElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(Color.White, RoseMistSurface)
                    )
                )
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Box(
                modifier = Modifier
                    .size(width = 160.dp, height = 166.dp)
                    .clickable(onClick = onPickNote)
                    .testTag("joy_jar_graphic"),
                contentAlignment = Alignment.Center,
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val w = size.width
                    val h = size.height

                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(SoftPetalPink.copy(alpha = 0.7f), Color.Transparent),
                            center = Offset(w * 0.5f, h * 0.58f),
                            radius = w * 0.54f,
                        ),
                        center = Offset(w * 0.5f, h * 0.58f),
                        radius = w * 0.54f,
                    )

                    // Jar lid
                    drawRoundRect(
                        color = ChampagneShimmer,
                        topLeft = Offset(w * 0.30f, h * 0.08f),
                        size = Size(w * 0.40f, h * 0.10f),
                        cornerRadius = CornerRadius(12f, 12f),
                    )
                    drawRoundRect(
                        color = RoseGold,
                        topLeft = Offset(w * 0.34f, h * 0.18f),
                        size = Size(w * 0.32f, h * 0.06f),
                        cornerRadius = CornerRadius(6f, 6f),
                    )

                    // Jar glass body
                    val jarPath = Path().apply {
                        moveTo(w * 0.34f, h * 0.24f)
                        cubicTo(w * 0.18f, h * 0.29f, w * 0.14f, h * 0.44f, w * 0.16f, h * 0.80f)
                        cubicTo(w * 0.17f, h * 0.90f, w * 0.26f, h * 0.94f, w * 0.50f, h * 0.94f)
                        cubicTo(w * 0.74f, h * 0.94f, w * 0.83f, h * 0.90f, w * 0.84f, h * 0.80f)
                        cubicTo(w * 0.86f, h * 0.44f, w * 0.82f, h * 0.29f, w * 0.66f, h * 0.24f)
                        close()
                    }
                    drawPath(
                        path = jarPath,
                        color = Color(0x99FFFFFF),
                    )
                    drawPath(
                        path = jarPath,
                        color = BlushAccent.copy(alpha = 0.58f),
                        style = Stroke(width = 3.5f),
                    )

                    // Glowing hearts/pearls inside jar
                    val tokens = listOf(
                        Triple(0.35f, 0.78f, BerryRose),
                        Triple(0.54f, 0.81f, ChampagneShimmer),
                        Triple(0.68f, 0.74f, DustyLavender),
                        Triple(0.42f, 0.67f, RoseGold),
                        Triple(0.58f, 0.64f, BlushAccent),
                        Triple(0.31f, 0.60f, BerryRose),
                        Triple(0.66f, 0.54f, ChampagneShimmer),
                        Triple(0.48f, 0.52f, BlushAccent),
                        Triple(0.39f, 0.44f, DustyLavender),
                    )
                    tokens.forEach { (fx, fy, color) ->
                        val c = Offset(w * fx, h * fy)
                        drawCircle(color = color.copy(alpha = 0.24f), radius = 19f, center = c)
                        drawCircle(color = color, radius = 9.5f, center = c)
                    }

                    // Glass highlight
                    drawLine(
                        color = Color.White.copy(alpha = 0.85f),
                        start = Offset(w * 0.24f, h * 0.40f),
                        end = Offset(w * 0.23f, h * 0.70f),
                        strokeWidth = 4.5f,
                    )
                }
            }

            Spacer(Modifier.height(10.dp))
            AnimatedContent(
                targetState = noteLabel to noteMessage,
                transitionSpec = { (fadeIn() + scaleIn(initialScale = 0.9f)) togetherWith fadeOut() },
                label = "joy_note_reveal",
            ) { (label, message) ->
                if (message != null && label != null) {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = ParchmentCream,
                        border = BorderStroke(1.dp, WaxGold.copy(alpha = 0.5f)),
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text(
                                text = label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = WaxRose,
                            )
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = message,
                                fontFamily = CaveatFontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 24.sp,
                                lineHeight = 29.sp,
                                color = InkPlum,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                } else {
                    Text(
                        text = "Tap the glowing jar to draw a sweet reminder written for Pilya.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftMauve,
                        textAlign = TextAlign.Center,
                    )
                }
            }

            Spacer(Modifier.height(18.dp))
            Button(
                onClick = onPickNote,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("pick_joy_note_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BerryRose,
                    contentColor = Color.White,
                ),
                shape = RoundedCornerShape(18.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.AutoAwesome,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(
                        if (drawnCount == 0) R.string.action_pick_note else R.string.action_pick_another
                    ),
                )
            }
        }
    }
}

@Composable
private fun PilyaHeightVsHeartCard(
    pulseGeneration: Int,
    onTapMeasure: () -> Unit,
) {
    var heartTarget by remember { mutableFloatStateOf(1f) }
    LaunchedEffect(pulseGeneration) {
        if (pulseGeneration > 0) {
            heartTarget = 0.25f
            delay(180L)
            heartTarget = 1f
        }
    }
    val heartFill by animateFloatAsState(
        targetValue = heartTarget,
        animationSpec = spring(dampingRatio = 0.48f, stiffness = Spring.StiffnessLow),
        label = "heart_meter_fill",
    )

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .clickable(onClick = onTapMeasure)
            .testTag("height_vs_heart_card"),
        shape = RoundedCornerShape(26.dp),
        color = PearlWhite,
        border = BorderStroke(1.dp, PetalBorder),
        shadowElevation = 4.dp,
    ) {
        Column(modifier = Modifier.padding(20.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = BerryRose,
                    modifier = Modifier.size(20.dp),
                )
                Text(
                    text = stringResource(R.string.meter_title),
                    style = MaterialTheme.typography.headlineSmall,
                    color = CocoaPlum,
                )
            }
            Spacer(Modifier.height(14.dp))

            MetricBarRow(
                label = stringResource(R.string.meter_height_label),
                valueText = stringResource(R.string.meter_height_value),
                fraction = 0.28f,
                barColor = DustyLavender,
                icon = Icons.Rounded.Height,
            )
            Spacer(Modifier.height(12.dp))
            MetricBarRow(
                label = stringResource(R.string.meter_heart_label),
                valueText = stringResource(R.string.meter_heart_value),
                fraction = heartFill,
                barColor = BerryRose,
                icon = Icons.Rounded.Favorite,
            )
            Spacer(Modifier.height(12.dp))
            MetricBarRow(
                label = stringResource(R.string.meter_joy_label),
                valueText = stringResource(R.string.meter_joy_value),
                fraction = heartFill,
                barColor = RoseGold,
                icon = Icons.Rounded.AutoAwesome,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.meter_tap_hint),
                style = MaterialTheme.typography.labelSmall,
                color = MutedRose,
            )
        }
    }
}

@Composable
private fun MetricBarRow(
    label: String,
    valueText: String,
    fraction: Float,
    barColor: Color,
    icon: ImageVector,
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = barColor,
                    modifier = Modifier.size(15.dp),
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = CocoaPlum,
                )
            }
            Text(
                text = valueText,
                style = MaterialTheme.typography.labelSmall,
                color = barColor,
            )
        }
        Spacer(Modifier.height(6.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(10.dp)
                .clip(CircleShape)
                .background(RoseMistSurface),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth(fraction.coerceIn(0.08f, 1f))
                    .height(10.dp)
                    .clip(CircleShape)
                    .background(barColor),
            )
        }
    }
}

@Composable
private fun PromiseCard(promise: PromiseItem) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = PearlWhite,
        border = BorderStroke(
            width = 1.dp,
            color = if (promise.isKeptPinned) BlushAccent.copy(alpha = 0.55f) else PetalBorder,
        ),
        shadowElevation = 3.dp,
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.Top,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = SoftPetalPink,
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = BerryRose,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = promise.tag,
                    style = MaterialTheme.typography.labelSmall,
                    color = RoseGold,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = promise.title,
                    style = MaterialTheme.typography.titleMedium,
                    color = CocoaPlum,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = promise.description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftMauve,
                )
            }
        }
    }
}
