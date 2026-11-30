package com.zeelauncher.core_datastore

import kotlinx.coroutines.flow.Flow

interface ZeePreferences {

    val soundEnabled: Flow<Boolean>

    val buttonLayout: Flow<String?>

    val performanceOverlayEnabled: Flow<Boolean>

    val performanceOverlayMode: Flow<String?>

    val performanceOverlayPosition: Flow<Pair<Int, Int>?>

    suspend fun setSoundEnabled(enabled: Boolean)

    suspend fun setButtonLayout(layout: String)

    suspend fun setPerformanceOverlayEnabled(enabled: Boolean)

    suspend fun setPerformanceOverlayMode(mode: String)

    suspend fun setPerformanceOverlayPosition(x: Int, y: Int)
}
