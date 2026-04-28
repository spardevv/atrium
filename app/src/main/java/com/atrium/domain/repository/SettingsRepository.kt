package com.atrium.domain.repository

interface SettingsRepository {
    fun isFirstRun(): Boolean
    fun setFirstRunCompleted()
}
