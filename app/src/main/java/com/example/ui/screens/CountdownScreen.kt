package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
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
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CountdownTimerItem
import com.example.ui.components.AsyncArtwork
import com.example.ui.components.accentColor
import com.example.ui.components.calculateRemaining
import com.example.ui.components.formatCurrentIstClock
import com.example.ui.components.formatTargetDateTime
import com.example.ui.theme.BerryRose
import com.example.ui.theme.BlushAccent
import com.example.ui.theme.BlushCanvas
import com.example.ui.theme.CaveatFontFamily
import com.example.ui.theme.ChampagneShimmer
import com.example.ui.theme.CocoaPlum
import com.example.ui.theme.GoldMistContainer
import com.example.ui.theme.MutedRose
import com.example.ui.theme.OnArtworkBlush
import com.example.ui.theme.OnArtworkCream
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.PetalBorder
import com.example.ui.theme.RoseGold
import com.example.ui.theme.RoseMistSurface
import com.example.ui.theme.ScrimPlum
import com.example.ui.theme.SoftMauve
import com.example.ui.theme.SoftPetalPink
import com.example.viewmodel.KeepsakeUiState

@Composable
fun CountdownScreen(
    uiState: KeepsakeUiState,
    onCelebrateClick: () -> Unit,
    onAddTimerClick: () -> Unit,
    onDeleteTimerClick: (String) -> Unit,
    onOpenCardsTab: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val primaryRemaining = calculateRemaining(uiState.primaryTargetEpochMillis, uiState.nowMillis)

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(bottom = 28.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            item(key = "hero_banner") {
                HeroBannerSection(
                    onCelebrateClick = onCelebrateClick,
                )
            }

            item(key = "primary_countdown") {
                PrimaryCountdownCard(
                    yearNumber = uiState.targetYearNumber,
                    nowMillis = uiState.nowMillis,
                    days = primaryRemaining.days,
                    hours = primaryRemaining.hours,
                    minutes = primaryRemaining.minutes,
                    seconds = primaryRemaining.seconds,
                    isReached = primaryRemaining.isReached,
                    onCelebrateClick = onCelebrateClick,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }

            item(key = "cards_teaser") {
                CardsProgressTeaser(
                    openedCount = uiState.openedCardCount,
                    totalCount = uiState.greetingCards.size,
                    onClick = onOpenCardsTab,
                    modifier = Modifier.padding(horizontal = 20.dp),
                )
            }

            item(key = "custom_timers_header") {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 20.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.custom_timers_title),
                            style = MaterialTheme.typography.headlineMedium,
                            color = CocoaPlum,
                        )
                        Text(
                            text = stringResource(R.string.custom_timers_subtitle),
                            style = MaterialTheme.typography.bodySmall,
                            color = MutedRose,
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    OutlinedButton(
                        onClick = onAddTimerClick,
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("add_timer_button"),
                        border = BorderStroke(1.dp, BerryRose.copy(alpha = 0.5f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = PearlWhite,
                            contentColor = BerryRose,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Add,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(Modifier.width(4.dp))
                        Text(
                            text = stringResource(R.string.action_add_timer),
                            maxLines = 1,
                        )
                    }
                }
            }

            if (uiState.allTimers.isEmpty()) {
                item(key = "empty_timers") {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 20.dp),
                        shape = RoundedCornerShape(24.dp),
                        color = PearlWhite,
                        border = BorderStroke(1.dp, PetalBorder),
                    ) {
                        Text(
                            text = stringResource(R.string.empty_timers_message),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftMauve,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(24.dp),
                        )
                    }
                }
            } else {
                items(items = uiState.allTimers, key = { it.id }) { timer ->
                    CustomTimerCard(
                        item = timer,
                        nowMillis = uiState.nowMillis,
                        onDelete = { onDeleteTimerClick(timer.id) },
                        onCelebrate = onCelebrateClick,
                        modifier = Modifier.padding(horizontal = 20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroBannerSection(
    onCelebrateClick: () -> Unit,
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 10.dp)
            .clip(RoundedCornerShape(30.dp))
            .aspectRatio(16f / 11f),
    ) {
        AsyncArtwork(
            resId = R.drawable.img_hero_pilya_1798730556069,
            contentDescription = stringResource(R.string.cd_hero_banner),
            modifier = Modifier.fillMaxSize(),
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        0f to Color(0x3335192B),
                        0.45f to Color(0x7035192B),
                        1f to ScrimPlum.copy(alpha = 0.88f),
                    )
                )
        )
        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth()
                .padding(horizontal = 22.dp, vertical = 20.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = BlushAccent.copy(alpha = 0.34f),
                border = BorderStroke(1.dp, ChampagneShimmer.copy(alpha = 0.65f)),
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = null,
                        tint = OnArtworkBlush,
                        modifier = Modifier.size(13.dp),
                    )
                    Text(
                        text = stringResource(R.string.hero_badge),
                        style = MaterialTheme.typography.labelSmall,
                        color = OnArtworkCream,
                    )
                }
            }
            Spacer(Modifier.height(10.dp))
            Text(
                text = stringResource(R.string.hero_title),
                style = MaterialTheme.typography.displayMedium,
                color = OnArtworkCream,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = stringResource(R.string.hero_subtitle),
                fontFamily = CaveatFontFamily,
                fontWeight = FontWeight.SemiBold,
                fontSize = 24.sp,
                color = OnArtworkBlush,
            )
        }
        IconButton(
            onClick = onCelebrateClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 12.dp, end = 12.dp)
                .testTag("hero_sparkle_button"),
        ) {
            Surface(
                shape = CircleShape,
                color = PearlWhite.copy(alpha = 0.9f),
                border = BorderStroke(1.dp, ChampagneShimmer.copy(alpha = 0.65f)),
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = stringResource(R.string.action_celebrate_now),
                        tint = BerryRose,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
        }
    }
}

@Composable
private fun PrimaryCountdownCard(
    yearNumber: Int,
    nowMillis: Long,
    days: Long,
    hours: Long,
    minutes: Long,
    seconds: Long,
    isReached: Boolean,
    onCelebrateClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = PearlWhite,
        border = BorderStroke(1.dp, PetalBorder),
        shadowElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(
                            Color.White,
                            RoseMistSurface.copy(alpha = 0.7f),
                        )
                    )
                )
                .padding(22.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Surface(
                shape = CircleShape,
                color = GoldMistContainer,
                border = BorderStroke(1.dp, ChampagneShimmer.copy(alpha = 0.5f)),
            ) {
                Text(
                    text = if (isReached) {
                        stringResource(R.string.countdown_arrived_title, yearNumber)
                    } else {
                        stringResource(R.string.countdown_new_year_label, yearNumber)
                    }.uppercase(),
                    style = MaterialTheme.typography.labelMedium,
                    color = RoseGold,
                    letterSpacing = 1.6.sp,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp),
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = "India Time • ${formatCurrentIstClock(nowMillis)}",
                style = MaterialTheme.typography.labelSmall.copy(
                    fontFeatureSettings = "tnum",
                ),
                color = SoftMauve,
            )
            Spacer(Modifier.height(16.dp))

            if (isReached) {
                Text(
                    text = stringResource(R.string.countdown_arrived_subtitle),
                    style = MaterialTheme.typography.bodyLarge,
                    color = CocoaPlum,
                    textAlign = TextAlign.Center,
                )
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    if (days > 0L) {
                        CountdownTile(
                            value = "%02d".format(days),
                            label = stringResource(R.string.label_days),
                            modifier = Modifier.weight(1f),
                        )
                    }
                    CountdownTile(
                        value = "%02d".format(hours),
                        label = stringResource(R.string.label_hours),
                        modifier = Modifier.weight(1f),
                    )
                    CountdownTile(
                        value = "%02d".format(minutes),
                        label = stringResource(R.string.label_minutes),
                        modifier = Modifier.weight(1f),
                    )
                    CountdownTile(
                        value = "%02d".format(seconds),
                        label = stringResource(R.string.label_seconds),
                        accent = RoseGold,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            Spacer(Modifier.height(20.dp))
            Button(
                onClick = onCelebrateClick,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("celebrate_now_button"),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BerryRose,
                    contentColor = Color.White,
                ),
                shape = RoundedCornerShape(18.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Celebration,
                    contentDescription = null,
                    modifier = Modifier.size(20.dp),
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = stringResource(R.string.action_celebrate_now),
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

@Composable
private fun CountdownTile(
    value: String,
    label: String,
    modifier: Modifier = Modifier,
    accent: Color = BerryRose,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(20.dp),
        color = BlushCanvas,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
    ) {
        Column(
            modifier = Modifier.padding(vertical = 14.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.displaySmall.copy(
                    fontFeatureSettings = "tnum",
                ),
                color = accent,
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = SoftMauve,
            )
        }
    }
}

@Composable
private fun CardsProgressTeaser(
    openedCount: Int,
    totalCount: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val progress = if (totalCount == 0) 0f else openedCount.toFloat() / totalCount.toFloat()
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(26.dp))
            .clickable(onClick = onClick)
            .testTag("cards_teaser_card"),
        shape = RoundedCornerShape(26.dp),
        color = PearlWhite,
        border = BorderStroke(1.dp, PetalBorder),
        shadowElevation = 4.dp,
    ) {
        Row(
            modifier = Modifier.padding(18.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Surface(
                shape = CircleShape,
                color = SoftPetalPink,
                modifier = Modifier.size(50.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Mail,
                        contentDescription = null,
                        tint = BerryRose,
                        modifier = Modifier.size(23.dp),
                    )
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.teaser_cards_title),
                    style = MaterialTheme.typography.titleMedium,
                    color = CocoaPlum,
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text = stringResource(R.string.teaser_cards_progress, openedCount, totalCount),
                    style = MaterialTheme.typography.bodySmall,
                    color = SoftMauve,
                )
                Spacer(Modifier.height(8.dp))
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
            Icon(
                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                contentDescription = stringResource(R.string.teaser_cards_cta),
                tint = BerryRose,
                modifier = Modifier.size(22.dp),
            )
        }
    }
}

@Composable
private fun CustomTimerCard(
    item: CountdownTimerItem,
    nowMillis: Long,
    onDelete: () -> Unit,
    onCelebrate: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val remaining = calculateRemaining(item.targetEpochMillis, nowMillis)
    val accent = item.mood.accentColor()

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(26.dp),
        color = PearlWhite,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.28f)),
        shadowElevation = 4.dp,
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.Top,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = item.title,
                        style = MaterialTheme.typography.headlineSmall,
                        color = CocoaPlum,
                    )
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = formatTargetDateTime(item.targetEpochMillis),
                        style = MaterialTheme.typography.labelSmall,
                        color = accent,
                    )
                }
                if (remaining.isReached) {
                    IconButton(
                        onClick = onCelebrate,
                        modifier = Modifier.testTag("celebrate_timer_${item.id}"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Celebration,
                            contentDescription = stringResource(R.string.cd_celebrate_timer),
                            tint = accent,
                        )
                    }
                } else if (!item.isBuiltIn) {
                    IconButton(
                        onClick = onDelete,
                        modifier = Modifier.testTag("delete_timer_${item.id}"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.DeleteOutline,
                            contentDescription = stringResource(R.string.cd_delete_timer),
                            tint = MutedRose,
                        )
                    }
                }
            }

            if (item.note.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = item.note,
                    style = MaterialTheme.typography.bodyMedium,
                    color = SoftMauve,
                )
            }

            Spacer(Modifier.height(14.dp))
            if (remaining.isReached) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = accent.copy(alpha = 0.14f),
                ) {
                    Text(
                        text = "The moment is here! Tap to celebrate.",
                        style = MaterialTheme.typography.labelMedium,
                        color = accent,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
            } else {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    MiniTimerUnit("${remaining.days}", "D", accent, Modifier.weight(1f))
                    MiniTimerUnit("%02d".format(remaining.hours), "H", accent, Modifier.weight(1f))
                    MiniTimerUnit("%02d".format(remaining.minutes), "M", accent, Modifier.weight(1f))
                    MiniTimerUnit("%02d".format(remaining.seconds), "S", accent, Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MiniTimerUnit(
    value: String,
    unit: String,
    accent: Color,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(14.dp),
        color = RoseMistSurface,
        border = BorderStroke(1.dp, accent.copy(alpha = 0.22f)),
    ) {
        Row(
            modifier = Modifier.padding(vertical = 10.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.Bottom,
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(fontFeatureSettings = "tnum"),
                color = CocoaPlum,
            )
            Spacer(Modifier.width(3.dp))
            Text(
                text = unit,
                style = MaterialTheme.typography.labelSmall,
                color = accent,
                modifier = Modifier.padding(bottom = 2.dp),
            )
        }
    }
}
