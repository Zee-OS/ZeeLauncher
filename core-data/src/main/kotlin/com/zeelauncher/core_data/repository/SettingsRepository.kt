package com.zeelauncher.core_data.repository

import com.zeelauncher.core_model.input.ButtonLayout
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {

    fun observeSoundEnabled(): Flow<Boolean>

    fun observeButtonLayout(): Flow<ButtonLayout>

    suspend fun setSoundEnabled(enabled: Boolean)

    suspend fun setButtonLayout(layout: ButtonLayout)
}
