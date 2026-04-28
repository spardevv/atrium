package com.atrium.data.repository

import android.content.Context
import com.atrium.domain.repository.SettingsRepository

class SettingsRepositoryImpl(context: Context) : SettingsRepository {
    private val prefs = context.getSharedPreferences("atrium_prefs", Context.MODE_PRIVATE)

    override fun isFirstRun(): Boolean {
        return prefs.getBoolean("is_first_run", true)
    }

    override fun setFirstRunCompleted() {
        prefs.edit().putBoolean("is_first_run", false).apply()
    }
}
