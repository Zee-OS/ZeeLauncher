package com.zeelauncher.core_data.datasource

import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.OverlayPosition
import com.zeelauncher.core_model.performance.PerformanceOverlayLayout
import kotlinx.coroutines.flow.Flow

internal interface PerformanceOverlayLocalDataSource {

    fun observeEnabled(): Flow<Boolean>

    fun observeLayout(): Flow<PerformanceOverlayLayout>

    suspend fun setEnabled(enabled: Boolean)

    suspend fun setMode(mode: OverlayMode)

    suspend fun setPosition(position: OverlayPosition)
}
