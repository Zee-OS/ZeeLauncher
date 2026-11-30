package com.zeelauncher.core_data.repository

import com.zeelauncher.core_common.dispatcher.IoDispatcher
import com.zeelauncher.core_data.attr.DataAttribute
import com.zeelauncher.core_data.datasource.SettingsLocalDataSource
import com.zeelauncher.core_model.input.ButtonLayout
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class SettingsRepositoryImpl @Inject constructor(
    private val settingsLocalDataSource: SettingsLocalDataSource,
    @param:IoDispatcher ioDispatcher: CoroutineDispatcher,
) : SettingsRepository {

    private val scope = CoroutineScope(SupervisorJob() + ioDispatcher)

    private val soundEnabled: StateFlow<Boolean> = settingsLocalDataSource.observeSoundEnabled()
        .stateIn(scope, SharingStarted.Eagerly, DataAttribute.Settings.DEFAULT_SOUND_ENABLED)

    private val buttonLayout: StateFlow<ButtonLayout> = settingsLocalDataSource.observeButtonLayout()
        .stateIn(scope, SharingStarted.Eagerly, DataAttribute.Settings.DefaultButtonLayout)

    override fun observeSoundEnabled(): Flow<Boolean> = soundEnabled

    override fun observeButtonLayout(): Flow<ButtonLayout> = buttonLayout

    override suspend fun setSoundEnabled(enabled: Boolean) {
        settingsLocalDataSource.setSoundEnabled(enabled)
    }

    override suspend fun setButtonLayout(layout: ButtonLayout) {
        settingsLocalDataSource.setButtonLayout(layout)
    }
}