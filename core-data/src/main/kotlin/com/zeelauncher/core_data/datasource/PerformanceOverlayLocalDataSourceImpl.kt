package com.zeelauncher.core_data.datasource

import com.zeelauncher.core_data.attr.DataAttribute
import com.zeelauncher.core_datastore.ZeePreferences
import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.OverlayPosition
import com.zeelauncher.core_model.performance.PerformanceOverlayLayout
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import javax.inject.Inject

internal class PerformanceOverlayLocalDataSourceImpl @Inject constructor(
    private val zeePreferences: ZeePreferences,
) : PerformanceOverlayLocalDataSource {

    override fun observeEnabled(): Flow<Boolean> = zeePreferences.performanceOverlayEnabled

    override fun observeLayout(): Flow<PerformanceOverlayLayout> = combine(
        zeePreferences.performanceOverlayMode,
        zeePreferences.performanceOverlayPosition,
    ) { storedMode, storedPosition ->
        PerformanceOverlayLayout(
            mode = OverlayMode.entries.firstOrNull { it.name == storedMode }
                ?: DataAttribute.PerformanceOverlay.DefaultMode,
            position = storedPosition?.let { (x, y) -> OverlayPosition(x, y) },
        )
    }

    override suspend fun setEnabled(enabled: Boolean) {
        zeePreferences.setPerformanceOverlayEnabled(enabled)
    }

    override suspend fun setMode(mode: OverlayMode) {
        zeePreferences.setPerformanceOverlayMode(mode.name)
    }

    override suspend fun setPosition(position: OverlayPosition) {
        zeePreferences.setPerformanceOverlayPosition(position.x, position.y)
    }
}
