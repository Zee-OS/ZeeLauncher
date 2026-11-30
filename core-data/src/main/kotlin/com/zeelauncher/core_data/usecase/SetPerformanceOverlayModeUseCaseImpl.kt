package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import com.zeelauncher.core_model.performance.OverlayMode
import javax.inject.Inject

internal class SetPerformanceOverlayModeUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : SetPerformanceOverlayModeUseCase {

    override suspend fun invoke(mode: OverlayMode) {
        performanceOverlayRepository.setMode(mode)
    }
}
