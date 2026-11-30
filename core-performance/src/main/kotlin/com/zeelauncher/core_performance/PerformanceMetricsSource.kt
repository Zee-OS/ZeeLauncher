package com.zeelauncher.core_performance

import com.zeelauncher.core_model.performance.PerformanceMetrics

interface PerformanceMetricsSource {

    fun read(): PerformanceMetrics
}
