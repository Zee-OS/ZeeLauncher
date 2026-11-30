package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import javax.inject.Inject

internal class HasUsageAccessUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : HasUsageAccessUseCase {

    override fun invoke(): Boolean = performanceOverlayRepository.hasUsageAccess()
}
