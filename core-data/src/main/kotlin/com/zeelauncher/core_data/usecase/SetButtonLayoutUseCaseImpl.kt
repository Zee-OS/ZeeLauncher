package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.SettingsRepository
import com.zeelauncher.core_model.input.ButtonLayout
import javax.inject.Inject

internal class SetButtonLayoutUseCaseImpl @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : SetButtonLayoutUseCase {

    override suspend fun invoke(layout: ButtonLayout) {
        settingsRepository.setButtonLayout(layout)
    }
}
