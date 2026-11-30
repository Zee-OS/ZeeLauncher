package com.zeelauncher.core_data.datasource

import com.zeelauncher.core_model.input.ButtonLayout
import kotlinx.coroutines.flow.Flow

internal interface SettingsLocalDataSource {

    fun observeSoundEnabled(): Flow<Boolean>

    fun observeButtonLayout(): Flow<ButtonLayout>

    suspend fun setSoundEnabled(enabled: Boolean)

    suspend fun setButtonLayout(layout: ButtonLayout)
}
