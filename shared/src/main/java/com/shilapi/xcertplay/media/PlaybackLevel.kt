package com.shilapi.xcertplay.media

import android.content.Context
import android.content.SharedPreferences

enum class PlaybackLevel(val key: String, private val initialPercent: Int) {
    MUSIC("music_percent", 60),
    GUIDANCE("guidance_percent", 100);

    fun percent(prefs: SharedPreferences?): Int =
        (prefs?.getInt(key, initialPercent) ?: initialPercent).coerceIn(0, 100)

    fun save(prefs: SharedPreferences, percent: Int) {
        prefs.edit().putInt(key, percent.coerceIn(0, 100)).apply()
    }

    companion object {
        fun preferences(context: Context): SharedPreferences =
            context.getSharedPreferences("carplay_playback_levels", Context.MODE_PRIVATE)
    }
}
