package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import javax.inject.Inject

internal class HasOverlayPermissionUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : HasOverlayPermissionUseCase {

    override fun invoke(): Boolean = performanceOverlayRepository.canDrawOverlays()
}
