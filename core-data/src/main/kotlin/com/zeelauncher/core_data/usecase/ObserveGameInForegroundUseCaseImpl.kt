package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

internal class ObserveGameInForegroundUseCaseImpl @Inject constructor(
    private val performanceOverlayRepository: PerformanceOverlayRepository,
) : ObserveGameInForegroundUseCase {

    override fun invoke(packageName: String): Flow<Boolean> =
        performanceOverlayRepository.observeGameInForeground(packageName)
}
