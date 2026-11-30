package com.zeelauncher.core_data.repository

import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.OverlayPosition
import com.zeelauncher.core_model.performance.PerformanceMetrics
import com.zeelauncher.core_model.performance.PerformanceOverlayLayout
import kotlinx.coroutines.flow.Flow

interface PerformanceOverlayRepository {

    fun observeEnabled(): Flow<Boolean>

    fun observeLayout(): Flow<PerformanceOverlayLayout>

    fun observeMetrics(): Flow<PerformanceMetrics>

    fun observeGameInForeground(packageName: String): Flow<Boolean>

    fun canDrawOverlays(): Boolean

    fun hasUsageAccess(): Boolean

    suspend fun setEnabled(enabled: Boolean)

    suspend fun setMode(mode: OverlayMode)

    suspend fun setPosition(position: OverlayPosition)

    fun showFor(packageName: String)

    fun hide()
}
