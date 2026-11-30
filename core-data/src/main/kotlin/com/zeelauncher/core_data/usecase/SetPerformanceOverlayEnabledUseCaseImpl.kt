package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import javax.inject.Inject

internal class SetPerformanceOverlayEnabledUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : SetPerformanceOverlayEnabledUseCase {

    override suspend fun invoke(enabled: Boolean) {
        performanceOverlayRepository.setEnabled(enabled)
    }
}
