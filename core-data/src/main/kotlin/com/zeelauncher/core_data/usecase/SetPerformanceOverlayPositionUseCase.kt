package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_model.performance.OverlayPosition

interface SetPerformanceOverlayPositionUseCase {

    suspend operator fun invoke(position: OverlayPosition)
}
