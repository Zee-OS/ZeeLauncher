package com.zeelauncher.core_data.usecase

import kotlinx.coroutines.flow.Flow

interface ObservePerformanceOverlayEnabledUseCase {

    operator fun invoke(): Flow<Boolean>
}
