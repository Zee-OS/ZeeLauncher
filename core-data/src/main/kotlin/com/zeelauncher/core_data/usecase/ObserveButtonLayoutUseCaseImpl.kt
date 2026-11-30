package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.SettingsRepository
import com.zeelauncher.core_model.input.ButtonLayout
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class ObserveButtonLayoutUseCaseImpl @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : ObserveButtonLayoutUseCase {

    override fun invoke(): Flow<ButtonLayout> = settingsRepository.observeButtonLayout()
}
