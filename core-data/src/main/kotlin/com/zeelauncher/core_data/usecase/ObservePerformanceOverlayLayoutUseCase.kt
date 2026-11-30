package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_model.performance.PerformanceOverlayLayout
import kotlinx.coroutines.flow.Flow

interface ObservePerformanceOverlayLayoutUseCase {

    operator fun invoke(): Flow<PerformanceOverlayLayout>
}
