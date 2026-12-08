package com.Sushefa7.Nugpiz.data.local

import android.content.Context
import android.content.SharedPreferences

class PreferencesStore(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("amazon_dispatch_floor", Context.MODE_PRIVATE)

    fun int(key: String, fallback: Int): Int = prefs.getInt(key, fallback)

    fun putInt(key: String, value: Int) {
        prefs.edit().putInt(key, value).apply()
    }

    fun bool(key: String, fallback: Boolean): Boolean = prefs.getBoolean(key, fallback)

    fun putBool(key: String, value: Boolean) {
        prefs.edit().putBoolean(key, value).apply()
    }

    fun text(key: String, fallback: String): String = prefs.getString(key, fallback) ?: fallback

    fun putText(key: String, value: String) {
        prefs.edit().putString(key, value).apply()
    }

    fun clearProgress(keys: List<String>) {
        val editor = prefs.edit()
        keys.forEach { editor.remove(it) }
        editor.apply()
    }

    companion object {
        const val KEY_BEST_SCORE = "best_score"
        const val KEY_HIGHEST_STAGE = "highest_stage"
        const val KEY_COINS = "coins"
        const val KEY_TOTAL_PARCELS = "total_parcels"
        const val KEY_LAST_RATING = "last_rating"
        const val KEY_STARS = "stage_stars"
        const val KEY_STICKERS = "stickers"
        const val KEY_MISSION_PROGRESS = "mission_progress"
        const val KEY_MISSIONS_CLAIMED = "missions_claimed"
        const val KEY_ZONE_CODES = "zone_codes"
        const val KEY_EXTENDED_SHIFT = "extended_shift"
        const val KEY_REDUCED_MOTION = "reduced_motion"

        val PROGRESS_KEYS = listOf(
            KEY_BEST_SCORE,
            KEY_HIGHEST_STAGE,
            KEY_COINS,
            KEY_TOTAL_PARCELS,
            KEY_LAST_RATING,
            KEY_STARS,
            KEY_STICKERS,
            KEY_MISSION_PROGRESS,
            KEY_MISSIONS_CLAIMED
        )
    }
}
