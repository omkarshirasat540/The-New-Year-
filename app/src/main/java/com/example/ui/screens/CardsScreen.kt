package com.example.ui.screens

import android.content.Intent
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.MarkEmailRead
import androidx.compose.material.icons.rounded.Share
import androidx.compose.material.icons.rounded.TouchApp
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CardFilter
import com.example.data.GreetingCardItem
import com.example.ui.components.AsyncArtwork
import com.example.ui.components.accentColor
import com.example.ui.theme.BerryRose
import com.example.ui.theme.CaveatFontFamily
import com.example.ui.theme.CocoaPlum
import com.example.ui.theme.InkPlum
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.MutedRose
import com.example.ui.theme.OnArtworkBlush
import com.example.ui.theme.OnArtworkCream
import com.example.ui.theme.ParchmentCream
import com.example.ui.theme.ParchmentEdge
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.PetalBorder
import com.example.ui.theme.RoseGold
import com.example.ui.theme.RoseMistSurface
import com.example.ui.theme.ScrimPlum
import com.example.ui.theme.SoftMauve
import com.example.ui.theme.SoftPetalPink
import com.example.ui.theme.WaxGold
import com.example.ui.theme.WaxRose
import com.example.viewmodel.KeepsakeUiState
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun CardsScreen(
    uiState: KeepsakeUiState,
    onFilterChange: (CardFilter) -> Unit,
    onToggleFlip: (String) -> Unit,
    onToggleFavorite: (String) -> Unit,
    onSendHug: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val haptic = LocalHapticFeedback.current
    val filtered = uiState.filteredCards
    val total = uiState.greetingCards.size
    val opened = uiState.openedCardCount
    val progress = if (total == 0) 0f else opened.toFloat() / total.toFloat()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp),
        ) {
            item(key = "cards_header") {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = stringResource(R.string.cards_header_title),
                        style = MaterialTheme.typography.displayMedium,
                        color = CocoaPlum,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = stringResource(R.string.cards_header_subtitle),
                        style = MaterialTheme.typography.bodyMedium,
                        color = SoftMauve,
                    )
                    Spacer(Modifier.height(14.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = stringResource(R.string.teaser_cards_progress, opened, total),
                            style = MaterialTheme.typography.labelMedium,
                            color = BerryRose,
                        )
                        if (uiState.hugCount > 0) {
                            Text(
                                text = stringResource(R.string.hugs_sent_label, uiState.hugCount),
                                style = MaterialTheme.typography.labelSmall,
                                color = RoseGold,
                            )
                        }
                    }
                    Spacer(Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(7.dp)
                            .clip(CircleShape),
                        color = BerryRose,
                        trackColor = SoftPetalPink,
                    )
                }
            }

            item(key = "cards_filters") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    val filters = listOf(
                        CardFilter.ALL to stringResource(R.string.filter_all),
                        CardFilter.UNOPENED to stringResource(R.string.filter_unopened),
                        CardFilter.FAVORITES to stringResource(R.string.filter_favorites),
                    )
                    filters.forEach { (filter, label) ->
                        val selected = uiState.cardFilter == filter
                        FilterChip(
                            selected = selected,
                            onClick = { onFilterChange(filter) },
                            label = { Text(label) },
                            modifier = Modifier.testTag("cards_filter_${filter.name.lowercase()}"),
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = SoftPetalPink,
                                selectedLabelColor = BerryRose,
                                containerColor = PearlWhite,
                                labelColor = SoftMauve,
                            ),
                            border = FilterChipDefaults.filterChipBorder(
                                enabled = true,
                                selected = selected,
                                borderColor = PetalBorder,
                                selectedBorderColor = BerryRose,
                            ),
                        )
                    }
                }
            }

            if (filtered.isEmpty()) {
                item(key = "cards_empty") {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(24.dp),
                        color = PearlWhite,
                        border = BorderStroke(1.dp, PetalBorder),
                    ) {
                        Column(
                            modifier = Modifier.padding(28.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Icon(
                                imageVector = if (uiState.cardFilter == CardFilter.FAVORITES) {
                                    Icons.Rounded.FavoriteBorder
                                } else {
                                    Icons.Rounded.MarkEmailRead
                                },
                                contentDescription = null,
                                tint = BerryRose,
                                modifier = Modifier.size(34.dp),
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text = stringResource(
                                    if (uiState.cardFilter == CardFilter.FAVORITES) {
                                        R.string.empty_cards_favorites
                                    } else {
                                        R.string.empty_cards_unopened
                                    }
                                ),
                                style = MaterialTheme.typography.bodyMedium,
                                color = SoftMauve,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }
                }
            } else {
                items(items = filtered, key = { it.id }) { card ->
                    FlippableGreetingCard(
                        card = card,
                        isFlipped = card.id in uiState.flippedCardIds,
                        onFlip = {
                            haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                            onToggleFlip(card.id)
                        },
                        onToggleFavorite = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onToggleFavorite(card.id)
                        },
                        onSendHug = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onSendHug()
                        },
                        onShare = {
                            val shareText = "${card.salutation}\n\n${card.body}\n\n— ${card.signOff}"
                            val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, card.title)
                                putExtra(Intent.EXTRA_TEXT, shareText)
                            }
                            context.startActivity(Intent.createChooser(sendIntent, card.title))
                        },
                    )
                }
            }
            item(key = "bottom_spacer") {
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun FlippableGreetingCard(
    card: GreetingCardItem,
    isFlipped: Boolean,
    onFlip: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSendHug: () -> Unit,
    onShare: () -> Unit,
) {
    val rotation by animateFloatAsState(
        targetValue = if (isFlipped) 180f else 0f,
        animationSpec = spring(
            dampingRatio = 0.78f,
            stiffness = Spring.StiffnessLow,
        ),
        label = "card_flip_${card.id}",
    )
    val accent = card.accentKind.accentColor()

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer {
                rotationY = rotation
                cameraDistance = 12f * density
            },
    ) {
        if (rotation <= 90f) {
            GreetingCardFront(
                card = card,
                accent = accent,
                onClick = onFlip,
                onToggleFavorite = onToggleFavorite,
            )
        } else {
            Box(
                modifier = Modifier.graphicsLayer { rotationY = 180f },
            ) {
                GreetingCardBack(
                    card = card,
                    onFlipBack = onFlip,
                    onToggleFavorite = onToggleFavorite,
                    onSendHug = onSendHug,
                    onShare = onShare,
                )
            }
        }
    }
}

@Composable
private fun GreetingCardFront(
    card: GreetingCardItem,
    accent: Color,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
) {
    val hasArtwork = card.imageRes != null
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(312.dp)
            .clip(RoundedCornerShape(30.dp))
            .clickable(onClick = onClick)
            .testTag("greeting_card_front_${card.id}"),
        shape = RoundedCornerShape(30.dp),
        color = PearlWhite,
        border = BorderStroke(1.dp, PetalBorder),
        shadowElevation = 6.dp,
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            if (hasArtwork && card.imageRes != null) {
                AsyncArtwork(
                    resId = card.imageRes,
                    contentDescription = stringResource(R.string.cd_card_art),
                    modifier = Modifier.fillMaxSize(),
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                0f to Color(0x3335192B),
                                0.45f to Color(0x6635192B),
                                1f to ScrimPlum.copy(alpha = 0.88f),
                            )
                        )
                )
            } else {
                FoilMotifBackground(accent = accent)
            }

            // Top badges & favorite button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.TopCenter)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Surface(
                    shape = CircleShape,
                    color = PearlWhite.copy(alpha = 0.92f),
                    border = BorderStroke(1.dp, accent.copy(alpha = 0.42f)),
                ) {
                    Text(
                        text = if (card.isOpened) {
                            "${card.badgeTag} • ${stringResource(R.string.badge_opened)}"
                        } else {
                            "${card.badgeTag} • ${stringResource(R.string.badge_new)}"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    )
                }

                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier.testTag("favorite_card_${card.id}"),
                ) {
                    Surface(
                        shape = CircleShape,
                        color = PearlWhite.copy(alpha = 0.9f),
                        border = BorderStroke(1.dp, PetalBorder),
                        modifier = Modifier.size(38.dp),
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = if (card.isFavorite) {
                                    Icons.Rounded.Favorite
                                } else {
                                    Icons.Rounded.FavoriteBorder
                                },
                                contentDescription = stringResource(
                                    if (card.isFavorite) R.string.cd_unfavorite_card else R.string.cd_favorite_card
                                ),
                                tint = BerryRose,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                    }
                }
            }

            // Bottom title overlay
            Column(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth()
                    .padding(22.dp),
            ) {
                Text(
                    text = card.title,
                    style = MaterialTheme.typography.displaySmall,
                    color = if (hasArtwork) OnArtworkCream else CocoaPlum,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = card.subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (hasArtwork) OnArtworkBlush else SoftMauve,
                )
                Spacer(Modifier.height(14.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.TouchApp,
                        contentDescription = null,
                        tint = if (hasArtwork) OnArtworkCream else accent,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = stringResource(R.string.hint_tap_to_open),
                        style = MaterialTheme.typography.labelMedium,
                        color = if (hasArtwork) OnArtworkCream else accent,
                    )
                }
            }
        }
    }
}

@Composable
private fun FoilMotifBackground(accent: Color) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.radialGradient(
                    listOf(
                        accent.copy(alpha = 0.22f),
                        RoseMistSurface,
                        ParchmentCream,
                    )
                )
            )
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val center = Offset(size.width * 0.5f, size.height * 0.42f)
            drawCircle(
                color = accent.copy(alpha = 0.14f),
                radius = size.minDimension * 0.28f,
                center = center,
            )
            val rayCount = 16
            for (i in 0 until rayCount) {
                val angle = (i * 2f * PI / rayCount).toFloat()
                val inner = size.minDimension * 0.11f
                val outer = size.minDimension * if (i % 2 == 0) 0.34f else 0.22f
                drawLine(
                    color = accent.copy(alpha = if (i % 2 == 0) 0.42f else 0.20f),
                    start = Offset(center.x + cos(angle) * inner, center.y + sin(angle) * inner),
                    end = Offset(center.x + cos(angle) * outer, center.y + sin(angle) * outer),
                    strokeWidth = if (i % 2 == 0) 2.5f else 1.5f,
                    cap = StrokeCap.Round,
                )
            }
        }
    }
}

@Composable
private fun GreetingCardBack(
    card: GreetingCardItem,
    onFlipBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onSendHug: () -> Unit,
    onShare: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .clickable(onClick = onFlipBack)
            .testTag("greeting_card_back_${card.id}"),
        shape = RoundedCornerShape(30.dp),
        color = ParchmentCream,
        border = BorderStroke(1.5.dp, WaxGold.copy(alpha = 0.52f)),
        shadowElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(ParchmentCream, ParchmentEdge)
                    )
                )
                .padding(22.dp),
        ) {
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
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = WaxGold,
                        modifier = Modifier.size(16.dp),
                    )
                    Text(
                        text = card.badgeTag,
                        style = MaterialTheme.typography.labelSmall,
                        color = WaxGold,
                    )
                }
                IconButton(
                    onClick = onToggleFavorite,
                    modifier = Modifier.testTag("favorite_card_back_${card.id}"),
                ) {
                    Icon(
                        imageVector = if (card.isFavorite) {
                            Icons.Rounded.Favorite
                        } else {
                            Icons.Rounded.FavoriteBorder
                        },
                        contentDescription = stringResource(
                            if (card.isFavorite) R.string.cd_unfavorite_card else R.string.cd_favorite_card
                        ),
                        tint = WaxRose,
                    )
                }
            }

            Spacer(Modifier.height(4.dp))
            Text(
                text = card.salutation,
                fontFamily = CaveatFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 31.sp,
                color = WaxRose,
            )
            Spacer(Modifier.height(10.dp))
            Text(
                text = card.body,
                style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp),
                color = InkPlum,
            )
            Spacer(Modifier.height(14.dp))
            Text(
                text = "— ${card.signOff}",
                fontFamily = CaveatFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                color = InkSecondary,
            )
            Spacer(Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Button(
                    onClick = onSendHug,
                    modifier = Modifier
                        .weight(1.25f)
                        .height(48.dp)
                        .testTag("send_hug_button_${card.id}"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BerryRose,
                        contentColor = Color.White,
                    ),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.VolunteerActivism,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.action_send_hug),
                        maxLines = 1,
                    )
                }
                OutlinedButton(
                    onClick = onShare,
                    modifier = Modifier
                        .weight(0.9f)
                        .height(48.dp)
                        .testTag("share_card_button_${card.id}"),
                    border = BorderStroke(1.dp, InkSecondary.copy(alpha = 0.4f)),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = InkPlum),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Share,
                        contentDescription = stringResource(R.string.cd_share_card),
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.width(6.dp))
                    Text(
                        text = stringResource(R.string.action_share_card),
                        maxLines = 1,
                    )
                }
            }

            Spacer(Modifier.height(8.dp))
            Text(
                text = stringResource(R.string.hint_tap_to_close),
                style = MaterialTheme.typography.labelSmall,
                color = MutedRose,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth(),
            )
        }
    }
}
