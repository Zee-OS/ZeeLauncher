package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_model.performance.PerformanceMetrics
import kotlinx.coroutines.flow.Flow

interface ObservePerformanceMetricsUseCase {

    operator fun invoke(): Flow<PerformanceMetrics>
}
