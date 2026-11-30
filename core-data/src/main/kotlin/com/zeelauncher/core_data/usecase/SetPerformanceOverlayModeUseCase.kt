package com.zeelauncher.core_data.usecase

import com.zeelauncher.core_model.performance.OverlayMode

interface SetPerformanceOverlayModeUseCase {

    suspend operator fun invoke(mode: OverlayMode)
}
