package com.zeelauncher.core_datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import com.zeelauncher.core_datastore.attr.DataStoreAttribute
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import javax.inject.Inject

internal class DataStoreZeePreferences @Inject constructor(
    private val dataStore: DataStore<Preferences>,
) : ZeePreferences {

    private val soundEnabledKey = booleanPreferencesKey(DataStoreAttribute.Preferences.SOUND_ENABLED_KEY)
    private val buttonLayoutKey = stringPreferencesKey(DataStoreAttribute.Preferences.BUTTON_LAYOUT_KEY)
    private val performanceOverlayEnabledKey =
        booleanPreferencesKey(DataStoreAttribute.Preferences.PERFORMANCE_OVERLAY_ENABLED_KEY)
    private val performanceOverlayModeKey =
        stringPreferencesKey(DataStoreAttribute.Preferences.PERFORMANCE_OVERLAY_MODE_KEY)
    private val performanceOverlayXKey = intPreferencesKey(DataStoreAttribute.Preferences.PERFORMANCE_OVERLAY_X_KEY)
    private val performanceOverlayYKey = intPreferencesKey(DataStoreAttribute.Preferences.PERFORMANCE_OVERLAY_Y_KEY)

    override val soundEnabled: Flow<Boolean> = dataStore.data
        .map { it[soundEnabledKey] ?: DataStoreAttribute.Preferences.DEFAULT_SOUND_ENABLED }
        .distinctUntilChanged()

    override val buttonLayout: Flow<String?> = dataStore.data
        .map { it[buttonLayoutKey] }
        .distinctUntilChanged()

    override val performanceOverlayEnabled: Flow<Boolean> = dataStore.data
        .map { it[performanceOverlayEnabledKey] ?: DataStoreAttribute.Preferences.DEFAULT_PERFORMANCE_OVERLAY_ENABLED }
        .distinctUntilChanged()

    override val performanceOverlayMode: Flow<String?> = dataStore.data
        .map { it[performanceOverlayModeKey] }
        .distinctUntilChanged()

    override val performanceOverlayPosition: Flow<Pair<Int, Int>?> = dataStore.data
        .map { preferences ->
            val x = preferences[performanceOverlayXKey]
            val y = preferences[performanceOverlayYKey]
            if (x != null && y != null) x to y else null
        }
        .distinctUntilChanged()

    override suspend fun setSoundEnabled(enabled: Boolean) {
        dataStore.edit { it[soundEnabledKey] = enabled }
    }

    override suspend fun setButtonLayout(layout: String) {
        dataStore.edit { it[buttonLayoutKey] = layout }
    }

    override suspend fun setPerformanceOverlayEnabled(enabled: Boolean) {
        dataStore.edit { it[performanceOverlayEnabledKey] = enabled }
    }

    override suspend fun setPerformanceOverlayMode(mode: String) {
        dataStore.edit { it[performanceOverlayModeKey] = mode }
    }

    override suspend fun setPerformanceOverlayPosition(x: Int, y: Int) {
        dataStore.edit {
            it[performanceOverlayXKey] = x
            it[performanceOverlayYKey] = y
        }
    }
}
