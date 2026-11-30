package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class ObservePerformanceOverlayEnabledUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : ObservePerformanceOverlayEnabledUseCase {

    override fun invoke(): Flow<Boolean> = performanceOverlayRepository.observeEnabled()
}
