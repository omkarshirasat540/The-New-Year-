package com.example.data

import androidx.annotation.DrawableRes

enum class TimerMood(val label: String) {
    GOLD("Golden Spark"),
    ROSE("Warm Blush"),
    STARLIGHT("Starlight"),
    AMBER("Cozy Glow"),
}

data class CountdownTimerItem(
    val id: String,
    val title: String,
    val note: String,
    val targetEpochMillis: Long,
    val mood: TimerMood = TimerMood.GOLD,
    val isBuiltIn: Boolean = false,
)

data class GreetingCardItem(
    val id: String,
    val title: String,
    val subtitle: String,
    val salutation: String,
    val body: String,
    val signOff: String,
    val badgeTag: String,
    val accentKind: TimerMood,
    @DrawableRes val imageRes: Int? = null,
    val isOpened: Boolean = false,
    val isFavorite: Boolean = false,
)

data class PromiseItem(
    val id: String,
    val title: String,
    val description: String,
    val tag: String,
    val isKeptPinned: Boolean = false,
)

data class JoyNote(
    val id: String,
    val label: String,
    val message: String,
)

data class WishItem(
    val id: String,
    val text: String,
    val isCompleted: Boolean = false,
    val createdAtMillis: Long = System.currentTimeMillis(),
)

enum class CardFilter {
    ALL,
    UNOPENED,
    FAVORITES,
}

enum class AppTab {
    COUNTDOWN,
    CARDS,
    PROMISES,
    LETTER,
}
