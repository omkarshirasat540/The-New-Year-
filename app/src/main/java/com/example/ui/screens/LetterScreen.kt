package com.example.ui.screens

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.DeleteOutline
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.KeepsakeContent
import com.example.data.WishItem
import com.example.ui.theme.BerryRose
import com.example.ui.theme.BlushAccent
import com.example.ui.theme.CaveatFontFamily
import com.example.ui.theme.ChampagneShimmer
import com.example.ui.theme.CocoaPlum
import com.example.ui.theme.InkPlum
import com.example.ui.theme.InkSecondary
import com.example.ui.theme.MutedRose
import com.example.ui.theme.ParchmentCream
import com.example.ui.theme.ParchmentEdge
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.PetalBorder
import com.example.ui.theme.RoseGold
import com.example.ui.theme.RoseMistSurface
import com.example.ui.theme.SoftMauve
import com.example.ui.theme.SoftPetalPink
import com.example.ui.theme.WaxGold
import com.example.ui.theme.WaxRose
import com.example.viewmodel.KeepsakeUiState

@Composable
fun LetterScreen(
    uiState: KeepsakeUiState,
    onUnsealLetter: () -> Unit,
    onLightSparkler: () -> Unit,
    onAddWish: (String) -> Unit,
    onToggleWish: (String) -> Unit,
    onDeleteWish: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val haptic = LocalHapticFeedback.current
    var wishDraft by remember { mutableStateOf("") }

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
            item(key = "letter_header") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = stringResource(R.string.letter_header_title),
                            style = MaterialTheme.typography.displayMedium,
                            color = CocoaPlum,
                        )
                        Text(
                            text = stringResource(R.string.letter_header_subtitle),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftMauve,
                        )
                    }
                    Spacer(Modifier.width(12.dp))
                    OutlinedButton(
                        onClick = {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onLightSparkler()
                        },
                        modifier = Modifier
                            .height(48.dp)
                            .testTag("sparkler_mode_button"),
                        border = BorderStroke(1.dp, RoseGold.copy(alpha = 0.6f)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = PearlWhite,
                            contentColor = RoseGold,
                        ),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.AutoAwesome,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.action_light_sparkler),
                            maxLines = 1,
                            fontSize = 12.sp,
                        )
                    }
                }
            }

            item(key = "wax_letter_body") {
                AnimatedContent(
                    targetState = uiState.isLetterUnsealed,
                    transitionSpec = { (fadeIn() + scaleIn(initialScale = 0.94f)) togetherWith fadeOut() },
                    label = "letter_unseal_transition",
                ) { unsealed ->
                    if (!unsealed) {
                        SealedEnvelopeView(
                            onBreakSeal = {
                                haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                                onUnsealLetter()
                            },
                        )
                    } else {
                        UnsealedLetterView()
                    }
                }
            }

            item(key = "wishes_header") {
                Column {
                    Text(
                        text = stringResource(R.string.wishes_section_title, uiState.targetYearNumber),
                        style = MaterialTheme.typography.headlineMedium,
                        color = CocoaPlum,
                    )
                    Text(
                        text = stringResource(R.string.wishes_section_subtitle),
                        style = MaterialTheme.typography.bodySmall,
                        color = MutedRose,
                    )
                    Spacer(Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        OutlinedTextField(
                            value = wishDraft,
                            onValueChange = { wishDraft = it },
                            placeholder = { Text(stringResource(R.string.hint_new_wish)) },
                            singleLine = true,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("wish_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = BerryRose,
                                unfocusedBorderColor = PetalBorder,
                                cursorColor = BerryRose,
                                focusedTextColor = CocoaPlum,
                                unfocusedTextColor = CocoaPlum,
                                focusedContainerColor = Color.White,
                                unfocusedContainerColor = PearlWhite,
                            ),
                            shape = RoundedCornerShape(16.dp),
                        )
                        Button(
                            onClick = {
                                if (wishDraft.isNotBlank()) {
                                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                                    onAddWish(wishDraft)
                                    wishDraft = ""
                                }
                            },
                            modifier = Modifier
                                .height(54.dp)
                                .testTag("add_wish_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = BerryRose,
                                contentColor = Color.White,
                            ),
                            shape = RoundedCornerShape(16.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Add,
                                contentDescription = stringResource(R.string.action_add_wish),
                            )
                        }
                    }
                }
            }

            if (uiState.wishes.isEmpty()) {
                item(key = "wishes_empty") {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        color = PearlWhite,
                        border = BorderStroke(1.dp, PetalBorder),
                    ) {
                        Text(
                            text = stringResource(R.string.empty_wishes_message),
                            style = MaterialTheme.typography.bodyMedium,
                            color = SoftMauve,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(22.dp),
                        )
                    }
                }
            } else {
                items(items = uiState.wishes, key = { it.id }) { wish ->
                    WishRowCard(
                        wish = wish,
                        onToggle = { onToggleWish(wish.id) },
                        onDelete = { onDeleteWish(wish.id) },
                    )
                }
            }

            item(key = "letter_bottom_pad") {
                Spacer(Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun SealedEnvelopeView(
    onBreakSeal: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(30.dp))
            .clickable(onClick = onBreakSeal)
            .testTag("break_wax_seal_card"),
        shape = RoundedCornerShape(30.dp),
        color = ParchmentCream,
        border = BorderStroke(1.5.dp, WaxGold.copy(alpha = 0.45f)),
        shadowElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.radialGradient(
                        listOf(
                            Color.White,
                            SoftPetalPink.copy(alpha = 0.65f),
                            ParchmentEdge,
                        )
                    )
                )
                .padding(vertical = 42.dp, horizontal = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "FOR MY BESTIE",
                style = MaterialTheme.typography.labelSmall,
                color = RoseGold,
                letterSpacing = 2.4.sp,
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = "Pilya",
                fontFamily = CaveatFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 50.sp,
                color = BerryRose,
            )
            Spacer(Modifier.height(22.dp))
            Surface(
                shape = CircleShape,
                color = WaxRose,
                border = BorderStroke(3.dp, ChampagneShimmer),
                shadowElevation = 8.dp,
                modifier = Modifier.size(84.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = Icons.Rounded.Favorite,
                        contentDescription = stringResource(R.string.wax_seal_label),
                        tint = Color.White,
                        modifier = Modifier.size(38.dp),
                    )
                }
            }
            Spacer(Modifier.height(22.dp))
            Text(
                text = stringResource(R.string.wax_seal_label),
                style = MaterialTheme.typography.titleMedium,
                color = CocoaPlum,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = stringResource(R.string.wax_seal_hint),
                style = MaterialTheme.typography.bodySmall,
                color = SoftMauve,
                textAlign = TextAlign.Center,
            )
        }
    }
}

@Composable
private fun UnsealedLetterView() {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(30.dp),
        color = ParchmentCream,
        border = BorderStroke(1.5.dp, WaxGold.copy(alpha = 0.55f)),
        shadowElevation = 6.dp,
    ) {
        Column(
            modifier = Modifier
                .background(
                    Brush.verticalGradient(
                        listOf(ParchmentCream, ParchmentEdge)
                    )
                )
                .padding(horizontal = 24.dp, vertical = 28.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = "My Dearest Pilya,",
                fontFamily = CaveatFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 35.sp,
                color = WaxRose,
            )
            KeepsakeContent.fullLetterParagraphs.forEach { paragraph ->
                Text(
                    text = paragraph,
                    style = MaterialTheme.typography.bodyLarge.copy(lineHeight = 25.sp),
                    color = InkPlum,
                )
            }
            Spacer(Modifier.height(6.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Icon(
                    imageVector = Icons.Rounded.Favorite,
                    contentDescription = null,
                    tint = WaxRose,
                    modifier = Modifier.size(18.dp),
                )
                Text(
                    text = "Always loving you & cheering for you,",
                    fontFamily = CaveatFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 24.sp,
                    color = InkSecondary,
                )
            }
            Text(
                text = "Your Best Friend Forever",
                fontFamily = CaveatFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 28.sp,
                color = WaxRose,
            )
        }
    }
}

@Composable
private fun WishRowCard(
    wish: WishItem,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onToggle)
            .testTag("wish_item_${wish.id}"),
        shape = RoundedCornerShape(20.dp),
        color = if (wish.isCompleted) RoseMistSurface else PearlWhite,
        border = BorderStroke(
            width = 1.dp,
            color = if (wish.isCompleted) BlushAccent.copy(alpha = 0.45f) else PetalBorder,
        ),
        shadowElevation = 2.dp,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            IconButton(
                onClick = onToggle,
                modifier = Modifier.testTag("toggle_wish_${wish.id}"),
            ) {
                Icon(
                    imageVector = if (wish.isCompleted) {
                        Icons.Rounded.CheckCircle
                    } else {
                        Icons.Rounded.RadioButtonUnchecked
                    },
                    contentDescription = null,
                    tint = if (wish.isCompleted) BerryRose else BlushAccent,
                )
            }
            Text(
                text = wish.text,
                style = MaterialTheme.typography.bodyMedium.copy(
                    textDecoration = if (wish.isCompleted) TextDecoration.LineThrough else TextDecoration.None,
                ),
                color = if (wish.isCompleted) MutedRose else CocoaPlum,
                modifier = Modifier.weight(1f),
            )
            IconButton(
                onClick = onDelete,
                modifier = Modifier.testTag("delete_wish_${wish.id}"),
            ) {
                Icon(
                    imageVector = Icons.Rounded.DeleteOutline,
                    contentDescription = stringResource(R.string.cd_delete_wish),
                    tint = MutedRose,
                )
            }
        }
    }
}
