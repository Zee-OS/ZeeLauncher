package com.zeelauncher.core_data.datasource

import com.zeelauncher.core_data.attr.DataAttribute
import com.zeelauncher.core_datastore.ZeePreferences
import com.zeelauncher.core_model.input.ButtonLayout
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class SettingsLocalDataSourceImpl @Inject constructor(
    private val zeePreferences: ZeePreferences,
) : SettingsLocalDataSource {

    override fun observeSoundEnabled(): Flow<Boolean> = zeePreferences.soundEnabled

    override fun observeButtonLayout(): Flow<ButtonLayout> = zeePreferences.buttonLayout.map { stored ->
        ButtonLayout.entries.firstOrNull { it.name == stored } ?: DataAttribute.Settings.DefaultButtonLayout
    }

    override suspend fun setSoundEnabled(enabled: Boolean) {
        zeePreferences.setSoundEnabled(enabled)
    }

    override suspend fun setButtonLayout(layout: ButtonLayout) {
        zeePreferences.setButtonLayout(layout.name)
    }
}
