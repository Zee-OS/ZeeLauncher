package com.zeelauncher.feature_settings.viewmodel

import androidx.compose.runtime.Immutable
import com.zeelauncher.core_common.constant.ZERO
import com.zeelauncher.core_common.locale.AppLanguage
import com.zeelauncher.core_model.input.ButtonLayout

enum class SettingsRow { DefaultLauncher, Language, ButtonLayout, Sound, PerformanceOverlay, Licenses }

enum class OverlayPermissionStep { Overlay, UsageAccess }

@Immutable
data class SettingsUiState(
    val rowIndex: Int = ZERO,
    val isDefaultLauncher: Boolean = false,
    val language: AppLanguage = AppLanguage.English,
    val buttonLayout: ButtonLayout = ButtonLayout.Xbox,
    val soundEnabled: Boolean = true,
    val performanceOverlayEnabled: Boolean = false,
    val hasOverlayPermission: Boolean = false,
    val hasUsageAccess: Boolean = false,
    val pendingPermissionStep: OverlayPermissionStep? = null,
    val isOverlayPermissionDialogVisible: Boolean = false,
    val versionName: String? = null,
    val isLicensesVisible: Boolean = false,
) {
    val selectedRow: SettingsRow get() = SettingsRow.entries[rowIndex]

    val isPerformanceOverlayOn: Boolean
        get() = performanceOverlayEnabled && hasOverlayPermission && hasUsageAccess
}

sealed interface SettingsEffect {
    data class OpenDefaultLauncher(val isDefault: Boolean) : SettingsEffect
    data object Recreate : SettingsEffect
    data object OpenSourceCode : SettingsEffect
    data object RequestOverlayPermission : SettingsEffect
    data object RequestUsageAccess : SettingsEffect
}
