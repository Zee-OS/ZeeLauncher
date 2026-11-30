package com.zeelauncher.core_data.repository

import com.zeelauncher.core_common.dispatcher.IoDispatcher
import com.zeelauncher.core_data.attr.DataAttribute
import com.zeelauncher.core_data.datasource.PerformanceOverlayLocalDataSource
import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.OverlayPosition
import com.zeelauncher.core_model.performance.PerformanceMetrics
import com.zeelauncher.core_model.performance.PerformanceOverlayLayout
import com.zeelauncher.core_performance.ForegroundAppSource
import com.zeelauncher.core_performance.OverlayPermission
import com.zeelauncher.core_performance.PerformanceMetricsSource
import com.zeelauncher.core_performance.PerformanceOverlayController
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.isActive
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
internal class PerformanceOverlayRepositoryImpl @Inject constructor(
    private val localDataSource: PerformanceOverlayLocalDataSource,
    private val metricsSource: PerformanceMetricsSource,
    private val overlayPermission: OverlayPermission,
    private val overlayController: PerformanceOverlayController,
    private val foregroundAppSource: ForegroundAppSource,
    @param:IoDispatcher private val ioDispatcher: CoroutineDispatcher,
) : PerformanceOverlayRepository {

    private val scope = CoroutineScope(SupervisorJob() + ioDispatcher)

    private val enabled: StateFlow<Boolean> = localDataSource.observeEnabled()
        .stateIn(scope, SharingStarted.Eagerly, DataAttribute.PerformanceOverlay.DEFAULT_ENABLED)

    private val layout: StateFlow<PerformanceOverlayLayout> = localDataSource.observeLayout()
        .stateIn(scope, SharingStarted.Eagerly, DataAttribute.PerformanceOverlay.DefaultLayout)

    override fun observeEnabled(): Flow<Boolean> = enabled

    override fun observeLayout(): Flow<PerformanceOverlayLayout> = layout

    override fun observeMetrics(): Flow<PerformanceMetrics> = flow {
        while (currentCoroutineContext().isActive) {
            emit(metricsSource.read())
            delay(DataAttribute.PerformanceOverlay.METRICS_INTERVAL_MILLIS)
        }
    }.flowOn(ioDispatcher)

    override fun observeGameInForeground(packageName: String): Flow<Boolean> = flow {
        if (!foregroundAppSource.hasUsageAccess()) {
            emit(true)
            return@flow
        }
        var foregroundPackage = packageName
        var since = System.currentTimeMillis()
        while (currentCoroutineContext().isActive) {
            val now = System.currentTimeMillis()
            foregroundAppSource.lastResumedPackage(since, now)?.let { foregroundPackage = it }
            since = now
            emit(foregroundPackage == packageName)
            delay(DataAttribute.PerformanceOverlay.FOREGROUND_CHECK_INTERVAL_MILLIS)
        }
    }.flowOn(ioDispatcher)

    override fun canDrawOverlays(): Boolean = overlayPermission.canDrawOverlays()

    override fun hasUsageAccess(): Boolean = foregroundAppSource.hasUsageAccess()

    override suspend fun setEnabled(enabled: Boolean) {
        localDataSource.setEnabled(enabled)
    }

    override suspend fun setMode(mode: OverlayMode) {
        localDataSource.setMode(mode)
    }

    override suspend fun setPosition(position: OverlayPosition) {
        localDataSource.setPosition(position)
    }

    override fun showFor(packageName: String) {
        if (enabled.value && canDrawOverlays() && hasUsageAccess()) overlayController.show(packageName)
    }

    override fun hide() {
        overlayController.hide()
    }
}
