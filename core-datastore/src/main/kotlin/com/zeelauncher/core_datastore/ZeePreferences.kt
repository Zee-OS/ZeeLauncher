package com.zeelauncher.core_datastore

import kotlinx.coroutines.flow.Flow

interface ZeePreferences {

    val soundEnabled: Flow<Boolean>

    val buttonLayout: Flow<String?>

    suspend fun setSoundEnabled(enabled: Boolean)

    suspend fun setButtonLayout(layout: String)
}
