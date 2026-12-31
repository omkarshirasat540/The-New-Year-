package com.example.ui.components

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CalendarMonth
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.KeepsakeContent
import com.example.data.TimerMood
import com.example.ui.theme.BerryRose
import com.example.ui.theme.CocoaPlum
import com.example.ui.theme.MutedRose
import com.example.ui.theme.PearlWhite
import com.example.ui.theme.PetalBorder
import com.example.ui.theme.RoseGold
import com.example.ui.theme.RoseMistSurface
import com.example.ui.theme.SoftMauve
import java.util.Calendar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddTimerSheet(
    onSave: (title: String, note: String, targetEpochMillis: Long, mood: TimerMood) -> Unit,
    onDismiss: () -> Unit,
) {
    val context = LocalContext.current
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    val initialTarget = remember {
        Calendar.getInstance(KeepsakeContent.INDIA_TIME_ZONE).apply {
            add(Calendar.DAY_OF_YEAR, 7)
            set(Calendar.HOUR_OF_DAY, 19)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }.timeInMillis
    }

    var title by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var targetMillis by remember { mutableLongStateOf(initialTarget) }
    var selectedMood by remember { mutableStateOf(TimerMood.ROSE) }
    var showError by remember { mutableStateOf(false) }

    val openDatePicker = {
        val cal = Calendar.getInstance(KeepsakeContent.INDIA_TIME_ZONE).apply { timeInMillis = targetMillis }
        DatePickerDialog(
            context,
            { _, year, month, dayOfMonth ->
                val updated = Calendar.getInstance(KeepsakeContent.INDIA_TIME_ZONE).apply {
                    timeInMillis = targetMillis
                    set(Calendar.YEAR, year)
                    set(Calendar.MONTH, month)
                    set(Calendar.DAY_OF_MONTH, dayOfMonth)
                }
                targetMillis = updated.timeInMillis
            },
            cal.get(Calendar.YEAR),
            cal.get(Calendar.MONTH),
            cal.get(Calendar.DAY_OF_MONTH),
        ).show()
    }

    val openTimePicker = {
        val cal = Calendar.getInstance(KeepsakeContent.INDIA_TIME_ZONE).apply { timeInMillis = targetMillis }
        TimePickerDialog(
            context,
            { _, hourOfDay, minute ->
                val updated = Calendar.getInstance(KeepsakeContent.INDIA_TIME_ZONE).apply {
                    timeInMillis = targetMillis
                    set(Calendar.HOUR_OF_DAY, hourOfDay)
                    set(Calendar.MINUTE, minute)
                    set(Calendar.SECOND, 0)
                    set(Calendar.MILLISECOND, 0)
                }
                targetMillis = updated.timeInMillis
            },
            cal.get(Calendar.HOUR_OF_DAY),
            cal.get(Calendar.MINUTE),
            false,
        ).show()
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = PearlWhite,
        contentColor = CocoaPlum,
        shape = RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp)
                .padding(bottom = 24.dp),
        ) {
            Text(
                text = stringResource(R.string.sheet_add_timer_title),
                style = MaterialTheme.typography.headlineMedium,
                color = CocoaPlum,
            )
            Spacer(Modifier.height(16.dp))

            OutlinedTextField(
                value = title,
                onValueChange = {
                    title = it
                    if (showError && it.isNotBlank()) showError = false
                },
                label = { Text(stringResource(R.string.label_timer_title)) },
                placeholder = { Text(stringResource(R.string.hint_timer_title)) },
                isError = showError,
                supportingText = if (showError) {
                    { Text(stringResource(R.string.error_timer_title_empty)) }
                } else {
                    null
                },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("timer_title_input"),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BerryRose,
                    unfocusedBorderColor = PetalBorder,
                    focusedLabelColor = BerryRose,
                    unfocusedLabelColor = SoftMauve,
                    cursorColor = BerryRose,
                    focusedTextColor = CocoaPlum,
                    unfocusedTextColor = CocoaPlum,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = RoseMistSurface,
                ),
            )
            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = note,
                onValueChange = { note = it },
                label = { Text(stringResource(R.string.label_timer_note)) },
                placeholder = { Text(stringResource(R.string.hint_timer_note)) },
                minLines = 2,
                maxLines = 3,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("timer_note_input"),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = BerryRose,
                    unfocusedBorderColor = PetalBorder,
                    focusedLabelColor = BerryRose,
                    unfocusedLabelColor = SoftMauve,
                    cursorColor = BerryRose,
                    focusedTextColor = CocoaPlum,
                    unfocusedTextColor = CocoaPlum,
                    focusedContainerColor = Color.White,
                    unfocusedContainerColor = RoseMistSurface,
                ),
            )
            Spacer(Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                OutlinedButton(
                    onClick = openDatePicker,
                    modifier = Modifier
                        .weight(1f)
                        .height(52.dp)
                        .testTag("timer_pick_date_button"),
                    border = BorderStroke(1.dp, PetalBorder),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = RoseMistSurface,
                        contentColor = CocoaPlum,
                    ),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.CalendarMonth,
                        contentDescription = stringResource(R.string.label_timer_date),
                        tint = RoseGold,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.size(8.dp))
                    Text(
                        text = formatTargetDateOnly(targetMillis),
                        maxLines = 1,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
                OutlinedButton(
                    onClick = openTimePicker,
                    modifier = Modifier
                        .weight(0.95f)
                        .height(52.dp)
                        .testTag("timer_pick_time_button"),
                    border = BorderStroke(1.dp, PetalBorder),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = RoseMistSurface,
                        contentColor = CocoaPlum,
                    ),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.Schedule,
                        contentDescription = stringResource(R.string.label_timer_time),
                        tint = BerryRose,
                        modifier = Modifier.size(18.dp),
                    )
                    Spacer(Modifier.size(6.dp))
                    Text(
                        text = formatTargetTimeOnly(targetMillis),
                        maxLines = 1,
                        style = MaterialTheme.typography.bodySmall,
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.label_timer_theme),
                style = MaterialTheme.typography.labelMedium,
                color = MutedRose,
            )
            Spacer(Modifier.height(8.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                TimerMood.entries.forEach { mood ->
                    val selected = mood == selectedMood
                    FilterChip(
                        selected = selected,
                        onClick = { selectedMood = mood },
                        label = { Text(mood.label) },
                        modifier = Modifier.testTag("timer_mood_${mood.name.lowercase()}"),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = mood.accentColor().copy(alpha = 0.16f),
                            selectedLabelColor = mood.accentColor(),
                            containerColor = RoseMistSurface,
                            labelColor = SoftMauve,
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = PetalBorder,
                            selectedBorderColor = mood.accentColor(),
                        ),
                    )
                }
            }

            Spacer(Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier
                        .weight(0.7f)
                        .height(50.dp)
                        .testTag("timer_cancel_button"),
                    colors = ButtonDefaults.textButtonColors(contentColor = SoftMauve),
                ) {
                    Text(stringResource(R.string.action_cancel))
                }
                Button(
                    onClick = {
                        if (title.isBlank()) {
                            showError = true
                        } else {
                            onSave(title, note, targetMillis, selectedMood)
                        }
                    },
                    modifier = Modifier
                        .weight(1.3f)
                        .height(50.dp)
                        .testTag("timer_save_button"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BerryRose,
                        contentColor = Color.White,
                    ),
                ) {
                    Text(stringResource(R.string.action_save_timer))
                }
            }
        }
    }
}
