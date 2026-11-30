package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import com.zeelauncher.core_model.performance.OverlayPosition
import javax.inject.Inject

internal class SetPerformanceOverlayPositionUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : SetPerformanceOverlayPositionUseCase {

    override suspend fun invoke(position: OverlayPosition) {
        performanceOverlayRepository.setPosition(position)
    }
}
