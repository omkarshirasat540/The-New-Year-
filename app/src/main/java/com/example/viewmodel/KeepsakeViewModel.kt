package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AppTab
import com.example.data.CardFilter
import com.example.data.CountdownTimerItem
import com.example.data.GreetingCardItem
import com.example.data.JoyNote
import com.example.data.KeepsakeContent
import com.example.data.KeepsakeRepository
import com.example.data.PromiseItem
import com.example.data.TimerMood
import com.example.data.WishItem
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID

data class KeepsakeUiState(
    val currentTab: AppTab = AppTab.COUNTDOWN,
    val nowMillis: Long = System.currentTimeMillis(),
    val primaryTargetEpochMillis: Long = KeepsakeContent.nextNewYearEpochMillis(),
    val targetYearNumber: Int = KeepsakeContent.nextNewYearNumber(),
    val builtInTimers: List<CountdownTimerItem> = KeepsakeContent.defaultTimers(),
    val customTimers: List<CountdownTimerItem> = emptyList(),
    val greetingCards: List<GreetingCardItem> = KeepsakeContent.greetingCards,
    val cardFilter: CardFilter = CardFilter.ALL,
    val flippedCardIds: Set<String> = emptySet(),
    val hugCount: Int = 0,
    val currentJoyNote: JoyNote? = null,
    val drawnJoyCount: Int = 0,
    val promises: List<PromiseItem> = KeepsakeContent.promises,
    val heartPulseGeneration: Int = 0,
    val isLetterUnsealed: Boolean = false,
    val wishes: List<WishItem> = KeepsakeContent.defaultWishes,
    val isCelebrationVisible: Boolean = false,
    val celebrationBurstToken: Int = 0,
    val isAddTimerSheetVisible: Boolean = false,
    val sparklerOverlayToken: Int = 0,
) {
    val allTimers: List<CountdownTimerItem>
        get() = customTimers + builtInTimers

    val openedCardCount: Int
        get() = greetingCards.count { it.isOpened }

    val filteredCards: List<GreetingCardItem>
        get() = when (cardFilter) {
            CardFilter.ALL -> greetingCards
            CardFilter.UNOPENED -> greetingCards.filter { !it.isOpened }
            CardFilter.FAVORITES -> greetingCards.filter { it.isFavorite }
        }
}

class KeepsakeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = KeepsakeRepository(application.applicationContext)

    private val _uiState = MutableStateFlow(loadInitialState())
    val uiState: StateFlow<KeepsakeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            while (true) {
                delay(1000L)
                _uiState.update { it.copy(nowMillis = System.currentTimeMillis()) }
            }
        }
    }

    private fun loadInitialState(): KeepsakeUiState {
        val opened = repository.loadOpenedCardIds()
        val favorites = repository.loadFavoriteCardIds()
        val cards = KeepsakeContent.greetingCards.map { card ->
            card.copy(
                isOpened = card.id in opened,
                isFavorite = card.id in favorites,
            )
        }
        return KeepsakeUiState(
            customTimers = repository.loadCustomTimers(),
            greetingCards = cards,
            hugCount = repository.loadHugCount(),
            isLetterUnsealed = repository.loadLetterUnsealed(),
            wishes = repository.loadWishes(),
        )
    }

    fun selectTab(tab: AppTab) {
        _uiState.update { it.copy(currentTab = tab) }
    }

    fun navigateBack(): Boolean {
        val state = _uiState.value
        return when {
            state.isCelebrationVisible -> {
                dismissCelebration()
                true
            }
            state.isAddTimerSheetVisible -> {
                dismissAddTimerSheet()
                true
            }
            state.currentTab != AppTab.COUNTDOWN -> {
                _uiState.update { it.copy(currentTab = AppTab.COUNTDOWN) }
                true
            }
            else -> false
        }
    }

    fun showAddTimerSheet() {
        _uiState.update { it.copy(isAddTimerSheetVisible = true) }
    }

    fun dismissAddTimerSheet() {
        _uiState.update { it.copy(isAddTimerSheetVisible = false) }
    }

    fun addCustomTimer(
        title: String,
        note: String,
        targetEpochMillis: Long,
        mood: TimerMood,
    ) {
        val cleanedTitle = title.trim()
        if (cleanedTitle.isEmpty()) return
        val newItem = CountdownTimerItem(
            id = "custom_${UUID.randomUUID()}",
            title = cleanedTitle,
            note = note.trim(),
            targetEpochMillis = targetEpochMillis,
            mood = mood,
            isBuiltIn = false,
        )
        _uiState.update { state ->
            val updated = listOf(newItem) + state.customTimers
            repository.saveCustomTimers(updated)
            state.copy(
                customTimers = updated,
                isAddTimerSheetVisible = false,
            )
        }
    }

    fun deleteCustomTimer(timerId: String) {
        _uiState.update { state ->
            val updated = state.customTimers.filterNot { it.id == timerId }
            repository.saveCustomTimers(updated)
            state.copy(customTimers = updated)
        }
    }

    fun setCardFilter(filter: CardFilter) {
        _uiState.update { it.copy(cardFilter = filter) }
    }

    fun toggleCardFlip(cardId: String) {
        _uiState.update { state ->
            val isCurrentlyFlipped = cardId in state.flippedCardIds
            val newFlipped = if (isCurrentlyFlipped) {
                state.flippedCardIds - cardId
            } else {
                state.flippedCardIds + cardId
            }
            val updatedCards = state.greetingCards.map { card ->
                if (card.id == cardId && !card.isOpened) {
                    card.copy(isOpened = true)
                } else {
                    card
                }
            }
            if (updatedCards != state.greetingCards) {
                repository.saveOpenedCardIds(updatedCards.filter { it.isOpened }.map { it.id }.toSet())
            }
            state.copy(
                flippedCardIds = newFlipped,
                greetingCards = updatedCards,
            )
        }
    }

    fun toggleFavoriteCard(cardId: String) {
        _uiState.update { state ->
            val updatedCards = state.greetingCards.map { card ->
                if (card.id == cardId) card.copy(isFavorite = !card.isFavorite) else card
            }
            repository.saveFavoriteCardIds(updatedCards.filter { it.isFavorite }.map { it.id }.toSet())
            state.copy(greetingCards = updatedCards)
        }
    }

    fun sendHug() {
        _uiState.update { state ->
            val nextCount = state.hugCount + 1
            repository.saveHugCount(nextCount)
            state.copy(
                hugCount = nextCount,
                sparklerOverlayToken = state.sparklerOverlayToken + 1,
            )
        }
    }

    fun pickRandomJoyNote() {
        val notes = KeepsakeContent.joyNotes
        _uiState.update { state ->
            val candidates = notes.filterNot { it.id == state.currentJoyNote?.id }
            val next = (if (candidates.isNotEmpty()) candidates else notes).random()
            state.copy(
                currentJoyNote = next,
                drawnJoyCount = state.drawnJoyCount + 1,
                sparklerOverlayToken = state.sparklerOverlayToken + 1,
            )
        }
    }

    fun pulseHeartMeter() {
        _uiState.update { it.copy(heartPulseGeneration = it.heartPulseGeneration + 1) }
    }

    fun unsealLetter() {
        repository.saveLetterUnsealed(true)
        _uiState.update {
            it.copy(
                isLetterUnsealed = true,
                sparklerOverlayToken = it.sparklerOverlayToken + 1,
            )
        }
    }

    fun addWish(text: String) {
        val cleaned = text.trim()
        if (cleaned.isEmpty()) return
        val newWish = WishItem(
            id = "wish_${UUID.randomUUID()}",
            text = cleaned,
        )
        _uiState.update { state ->
            val updated = listOf(newWish) + state.wishes
            repository.saveWishes(updated)
            state.copy(
                wishes = updated,
                sparklerOverlayToken = state.sparklerOverlayToken + 1,
            )
        }
    }

    fun toggleWishCompleted(wishId: String) {
        _uiState.update { state ->
            val updated = state.wishes.map { wish ->
                if (wish.id == wishId) wish.copy(isCompleted = !wish.isCompleted) else wish
            }
            repository.saveWishes(updated)
            state.copy(wishes = updated)
        }
    }

    fun deleteWish(wishId: String) {
        _uiState.update { state ->
            val updated = state.wishes.filterNot { it.id == wishId }
            repository.saveWishes(updated)
            state.copy(wishes = updated)
        }
    }

    fun showCelebration() {
        _uiState.update {
            it.copy(
                isCelebrationVisible = true,
                celebrationBurstToken = it.celebrationBurstToken + 1,
            )
        }
    }

    fun triggerMoreFireworks() {
        _uiState.update { it.copy(celebrationBurstToken = it.celebrationBurstToken + 1) }
    }

    fun triggerSparklerOverlay() {
        _uiState.update { it.copy(sparklerOverlayToken = it.sparklerOverlayToken + 1) }
    }

    fun dismissCelebration() {
        _uiState.update { it.copy(isCelebrationVisible = false) }
    }
}
