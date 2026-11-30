package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import javax.inject.Inject

internal class HidePerformanceOverlayUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : HidePerformanceOverlayUseCase {

    override fun invoke() {
        performanceOverlayRepository.hide()
    }
}
