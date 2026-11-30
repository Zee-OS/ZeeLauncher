package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import com.zeelauncher.core_model.performance.PerformanceOverlayLayout
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class ObservePerformanceOverlayLayoutUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : ObservePerformanceOverlayLayoutUseCase {

    override fun invoke(): Flow<PerformanceOverlayLayout> = performanceOverlayRepository.observeLayout()
}
