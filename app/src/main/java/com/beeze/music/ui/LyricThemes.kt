package com.beeze.music.ui

import android.content.Context
import com.syncedlyrics.sdk.BackgroundStyle
import com.syncedlyrics.sdk.LyricStyle
import com.syncedlyrics.sdk.ParticleMode

/** SyncedLyrics 外观选择。宿主持久化选项，并在 View 创建后恢复。 */
object LyricThemes {
    val modes = LyricStyle.entries
    val backgrounds = BackgroundStyle.entries
    val particles = ParticleMode.entries
    private const val PREFS = "beeze"
    private const val KEY = "synced_lyric_style_v1"
    private const val BACKGROUND_KEY = "synced_lyric_background_v1"
    private const val PARTICLE_KEY = "synced_lyric_particle_v1"
    private const val LINE_HIGHLIGHT_KEY = "synced_lyric_line_highlight_v1"
    private val DEFAULT_INDEX = modes.indexOf(LyricStyle.PENDOLO)

    private fun preferences(context: Context) =
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)

    private fun index(context: Context): Int {
        val stored = preferences(context).getInt(KEY, DEFAULT_INDEX)
        return stored.coerceIn(modes.indices)
    }

    fun current(context: Context): LyricStyle = modes[index(context)]

    fun select(context: Context, mode: LyricStyle) {
        preferences(context).edit().putInt(KEY, modes.indexOf(mode)).apply()
    }

    fun currentBackground(context: Context): BackgroundStyle {
        val stored = preferences(context).getInt(BACKGROUND_KEY, backgrounds.indexOf(BackgroundStyle.LIQUID))
        return backgrounds[stored.coerceIn(backgrounds.indices)]
    }

    fun selectBackground(context: Context, mode: BackgroundStyle) {
        preferences(context).edit().putInt(BACKGROUND_KEY, backgrounds.indexOf(mode)).apply()
    }

    fun currentParticle(context: Context): ParticleMode {
        val stored = preferences(context).getString(PARTICLE_KEY, null)
        return particles.firstOrNull { it.name == stored } ?: ParticleMode.SUBTLE
    }

    fun selectParticle(context: Context, mode: ParticleMode) {
        preferences(context).edit().putString(PARTICLE_KEY, mode.name).apply()
    }

    fun lineHighlightEnabled(context: Context): Boolean =
        preferences(context).getBoolean(LINE_HIGHLIGHT_KEY, false)

    fun setLineHighlightEnabled(context: Context, enabled: Boolean) {
        preferences(context).edit().putBoolean(LINE_HIGHLIGHT_KEY, enabled).apply()
    }
}
