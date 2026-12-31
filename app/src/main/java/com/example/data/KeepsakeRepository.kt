package com.example.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject

class KeepsakeRepository(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadOpenedCardIds(): Set<String> =
        prefs.getStringSet(KEY_OPENED_CARDS, emptySet())?.toSet() ?: emptySet()

    fun saveOpenedCardIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_OPENED_CARDS, ids).apply()
    }

    fun loadFavoriteCardIds(): Set<String> =
        prefs.getStringSet(KEY_FAVORITE_CARDS, emptySet())?.toSet() ?: emptySet()

    fun saveFavoriteCardIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_FAVORITE_CARDS, ids).apply()
    }

    fun loadHugCount(): Int = prefs.getInt(KEY_HUG_COUNT, 0)

    fun saveHugCount(count: Int) {
        prefs.edit().putInt(KEY_HUG_COUNT, count).apply()
    }

    fun loadLetterUnsealed(): Boolean = prefs.getBoolean(KEY_LETTER_UNSEALED, false)

    fun saveLetterUnsealed(unsealed: Boolean) {
        prefs.edit().putBoolean(KEY_LETTER_UNSEALED, unsealed).apply()
    }

    fun loadCustomTimers(): List<CountdownTimerItem> {
        val raw = prefs.getString(KEY_CUSTOM_TIMERS, null) ?: return emptyList()
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    val moodName = obj.optString("mood", TimerMood.GOLD.name)
                    val mood = runCatching { TimerMood.valueOf(moodName) }.getOrDefault(TimerMood.GOLD)
                    add(
                        CountdownTimerItem(
                            id = obj.getString("id"),
                            title = obj.getString("title"),
                            note = obj.optString("note", ""),
                            targetEpochMillis = obj.getLong("targetEpochMillis"),
                            mood = mood,
                            isBuiltIn = false,
                        )
                    )
                }
            }
        }.getOrDefault(emptyList())
    }

    fun saveCustomTimers(timers: List<CountdownTimerItem>) {
        val array = JSONArray()
        timers.forEach { timer ->
            array.put(
                JSONObject().apply {
                    put("id", timer.id)
                    put("title", timer.title)
                    put("note", timer.note)
                    put("targetEpochMillis", timer.targetEpochMillis)
                    put("mood", timer.mood.name)
                }
            )
        }
        prefs.edit().putString(KEY_CUSTOM_TIMERS, array.toString()).apply()
    }

    fun loadWishes(): List<WishItem> {
        val raw = prefs.getString(KEY_WISHES, null) ?: return KeepsakeContent.defaultWishes
        return runCatching {
            val array = JSONArray(raw)
            buildList {
                for (i in 0 until array.length()) {
                    val obj = array.getJSONObject(i)
                    add(
                        WishItem(
                            id = obj.getString("id"),
                            text = obj.getString("text"),
                            isCompleted = obj.optBoolean("isCompleted", false),
                            createdAtMillis = obj.optLong("createdAtMillis", System.currentTimeMillis()),
                        )
                    )
                }
            }
        }.getOrDefault(KeepsakeContent.defaultWishes)
    }

    fun saveWishes(wishes: List<WishItem>) {
        val array = JSONArray()
        wishes.forEach { wish ->
            array.put(
                JSONObject().apply {
                    put("id", wish.id)
                    put("text", wish.text)
                    put("isCompleted", wish.isCompleted)
                    put("createdAtMillis", wish.createdAtMillis)
                }
            )
        }
        prefs.edit().putString(KEY_WISHES, array.toString()).apply()
    }

    private companion object {
        const val PREFS_NAME = "dear_pilya_keepsake_prefs"
        const val KEY_OPENED_CARDS = "opened_cards"
        const val KEY_FAVORITE_CARDS = "favorite_cards"
        const val KEY_HUG_COUNT = "hug_count"
        const val KEY_LETTER_UNSEALED = "letter_unsealed"
        const val KEY_CUSTOM_TIMERS = "custom_timers_json"
        const val KEY_WISHES = "wishes_json"
    }
}
