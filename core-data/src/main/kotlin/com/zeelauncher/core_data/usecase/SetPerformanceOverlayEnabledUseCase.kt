package com.zeelauncher.core_data.usecase

interface SetPerformanceOverlayEnabledUseCase {

    suspend operator fun invoke(enabled: Boolean)
}
