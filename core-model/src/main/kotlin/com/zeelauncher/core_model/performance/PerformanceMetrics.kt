package com.zeelauncher.core_model.performance

data class PerformanceMetrics(
    val batteryTemperatureCelsius: Float?,
    val batteryPercent: Int?,
    val ramUsedBytes: Long?,
    val fps: Int? = null,
    val cpuTemperatureCelsius: Float? = null,
)
