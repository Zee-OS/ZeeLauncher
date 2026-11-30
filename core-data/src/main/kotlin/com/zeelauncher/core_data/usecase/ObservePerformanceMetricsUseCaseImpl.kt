package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import com.zeelauncher.core_model.performance.PerformanceMetrics
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class ObservePerformanceMetricsUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : ObservePerformanceMetricsUseCase {

    override fun invoke(): Flow<PerformanceMetrics> = performanceOverlayRepository.observeMetrics()
}
