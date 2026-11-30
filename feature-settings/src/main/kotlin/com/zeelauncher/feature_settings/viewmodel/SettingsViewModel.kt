package com.zeelauncher.feature_settings.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.zeelauncher.core_common.constant.MINUS_ONE
import com.zeelauncher.core_common.constant.ONE
import com.zeelauncher.core_common.constant.ZERO
import com.zeelauncher.core_common.locale.AppLanguage
import com.zeelauncher.core_data.usecase.GetAppLanguageUseCase
import com.zeelauncher.core_data.usecase.GetLauncherVersionUseCase
import com.zeelauncher.core_data.usecase.HasOverlayPermissionUseCase
import com.zeelauncher.core_data.usecase.HasUsageAccessUseCase
import com.zeelauncher.core_data.usecase.IsDefaultLauncherUseCase
import com.zeelauncher.core_data.usecase.ObserveButtonLayoutUseCase
import com.zeelauncher.core_data.usecase.ObservePerformanceOverlayEnabledUseCase
import com.zeelauncher.core_data.usecase.ObserveSoundEnabledUseCase
import com.zeelauncher.core_data.usecase.SetAppLanguageUseCase
import com.zeelauncher.core_data.usecase.SetButtonLayoutUseCase
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayEnabledUseCase
import com.zeelauncher.core_data.usecase.SetSoundEnabledUseCase
import com.zeelauncher.core_input.ZeeAction
import com.zeelauncher.core_model.input.ButtonLayout
import com.zeelauncher.feature_settings.attr.SettingsFeatureAttribute
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    observeSoundEnabledUseCase: ObserveSoundEnabledUseCase,
    observeButtonLayoutUseCase: ObserveButtonLayoutUseCase,
    observePerformanceOverlayEnabledUseCase: ObservePerformanceOverlayEnabledUseCase,
    getLauncherVersionUseCase: GetLauncherVersionUseCase,
    private val setSoundEnabledUseCase: SetSoundEnabledUseCase,
    private val setButtonLayoutUseCase: SetButtonLayoutUseCase,
    private val getAppLanguageUseCase: GetAppLanguageUseCase,
    private val setAppLanguageUseCase: SetAppLanguageUseCase,
    private val isDefaultLauncherUseCase: IsDefaultLauncherUseCase,
    private val setPerformanceOverlayEnabledUseCase: SetPerformanceOverlayEnabledUseCase,
    private val hasOverlayPermissionUseCase: HasOverlayPermissionUseCase,
    private val hasUsageAccessUseCase: HasUsageAccessUseCase,
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    private val _effects = MutableSharedFlow<SettingsEffect>(
        extraBufferCapacity = SettingsFeatureAttribute.ViewModel.EFFECT_BUFFER_CAPACITY,
    )
    val effects: SharedFlow<SettingsEffect> = _effects.asSharedFlow()

    init {
        observeSoundEnabledUseCase()
            .onEach { enabled -> _uiState.update { it.copy(soundEnabled = enabled) } }
            .launchIn(viewModelScope)

        observeButtonLayoutUseCase()
            .onEach { layout -> _uiState.update { it.copy(buttonLayout = layout) } }
            .launchIn(viewModelScope)

        observePerformanceOverlayEnabledUseCase()
            .onEach { enabled -> _uiState.update { it.copy(performanceOverlayEnabled = enabled) } }
            .launchIn(viewModelScope)

        viewModelScope.launch {
            val versionName = getLauncherVersionUseCase()
            _uiState.update { it.copy(versionName = versionName) }
        }
        refresh()
    }

    fun refresh() {
        val pendingStep = _uiState.value.pendingPermissionStep
        _uiState.update {
            it.copy(
                isDefaultLauncher = isDefaultLauncherUseCase(),
                language = getAppLanguageUseCase(),
                hasOverlayPermission = hasOverlayPermissionUseCase(),
                hasUsageAccess = hasUsageAccessUseCase(),
                pendingPermissionStep = null,
            )
        }
        if (pendingStep != null) continuePerformanceOverlaySetup(pendingStep)
    }

    fun onAction(action: ZeeAction): Boolean {
        val state = _uiState.value
        return when (action) {
            ZeeAction.Up -> {
                moveRow(MINUS_ONE)
                true
            }
            ZeeAction.Down -> {
                moveRow(ONE)
                true
            }
            ZeeAction.Confirm -> {
                activate(state.selectedRow)
                true
            }
            ZeeAction.Left -> stepOption(state.selectedRow, MINUS_ONE)
            ZeeAction.Right -> stepOption(state.selectedRow, ONE)
            ZeeAction.Back, ZeeAction.PreviousTab, ZeeAction.NextTab, ZeeAction.AppInfo, ZeeAction.Menu, ZeeAction.Search -> false
        }
    }

    fun onLicensesAction(action: ZeeAction): Boolean {
        when (action) {
            ZeeAction.Confirm -> openSourceCode()
            ZeeAction.Back -> closeLicenses()
            else -> Unit
        }
        return true
    }

    fun onRowClick(row: SettingsRow) {
        focusRow(row)
        activate(row)
    }

    fun onLanguageClick(language: AppLanguage) {
        focusRow(SettingsRow.Language)
        selectLanguage(language)
    }

    fun onButtonLayoutClick(layout: ButtonLayout) {
        focusRow(SettingsRow.ButtonLayout)
        selectButtonLayout(layout)
    }

    fun onOverlayPermissionDialogAction(action: ZeeAction): Boolean {
        when (action) {
            ZeeAction.Confirm -> confirmOverlayPermissions()
            ZeeAction.Back -> dismissOverlayPermissionDialog()
            else -> Unit
        }
        return true
    }

    fun confirmOverlayPermissions() {
        dismissOverlayPermissionDialog()
        requestPermission(
            if (_uiState.value.hasOverlayPermission) {
                OverlayPermissionStep.UsageAccess
            } else {
                OverlayPermissionStep.Overlay
            },
        )
    }

    fun dismissOverlayPermissionDialog() {
        _uiState.update { it.copy(isOverlayPermissionDialogVisible = false) }
    }

    fun openSourceCode() {
        closeLicenses()
        _effects.tryEmit(SettingsEffect.OpenSourceCode)
    }

    fun closeLicenses() {
        _uiState.update { it.copy(isLicensesVisible = false) }
    }

    private fun activate(row: SettingsRow) {
        val state = _uiState.value
        when (row) {
            SettingsRow.DefaultLauncher -> _effects.tryEmit(SettingsEffect.OpenDefaultLauncher(state.isDefaultLauncher))
            SettingsRow.Language -> selectLanguage(AppLanguage.entries[(state.language.ordinal + ONE) % AppLanguage.entries.size])
            SettingsRow.ButtonLayout -> selectButtonLayout(
                ButtonLayout.entries[(state.buttonLayout.ordinal + ONE) % ButtonLayout.entries.size],
            )
            SettingsRow.Sound -> viewModelScope.launch { setSoundEnabledUseCase(!state.soundEnabled) }
            SettingsRow.PerformanceOverlay -> togglePerformanceOverlay(state)
            SettingsRow.Licenses -> _uiState.update { it.copy(isLicensesVisible = true) }
        }
    }

    private fun stepOption(row: SettingsRow, delta: Int): Boolean {
        val state = _uiState.value
        return when (row) {
            SettingsRow.Language -> {
                val target = AppLanguage.entries.getOrNull(state.language.ordinal + delta) ?: return false
                selectLanguage(target)
                true
            }
            SettingsRow.ButtonLayout -> {
                val target = ButtonLayout.entries.getOrNull(state.buttonLayout.ordinal + delta) ?: return false
                selectButtonLayout(target)
                true
            }
            SettingsRow.DefaultLauncher,
            SettingsRow.Sound,
            SettingsRow.PerformanceOverlay,
            SettingsRow.Licenses,
            -> false
        }
    }

    private fun togglePerformanceOverlay(state: SettingsUiState) {
        when {
            state.isPerformanceOverlayOn -> viewModelScope.launch { setPerformanceOverlayEnabledUseCase(false) }
            state.hasOverlayPermission && state.hasUsageAccess ->
                viewModelScope.launch { setPerformanceOverlayEnabledUseCase(true) }
            else -> _uiState.update { it.copy(isOverlayPermissionDialogVisible = true) }
        }
    }

    private fun continuePerformanceOverlaySetup(step: OverlayPermissionStep) {
        val state = _uiState.value
        when {
            !state.hasOverlayPermission -> Unit
            step == OverlayPermissionStep.Overlay && !state.hasUsageAccess ->
                requestPermission(OverlayPermissionStep.UsageAccess)
            state.hasUsageAccess -> viewModelScope.launch { setPerformanceOverlayEnabledUseCase(true) }
        }
    }

    private fun requestPermission(step: OverlayPermissionStep) {
        _uiState.update { it.copy(pendingPermissionStep = step) }
        _effects.tryEmit(
            when (step) {
                OverlayPermissionStep.Overlay -> SettingsEffect.RequestOverlayPermission
                OverlayPermissionStep.UsageAccess -> SettingsEffect.RequestUsageAccess
            },
        )
    }

    private fun selectButtonLayout(layout: ButtonLayout) {
        if (layout == _uiState.value.buttonLayout) return
        _uiState.update { it.copy(buttonLayout = layout) }
        viewModelScope.launch { setButtonLayoutUseCase(layout) }
    }

    private fun selectLanguage(language: AppLanguage) {
        if (language == _uiState.value.language) return
        val needsRecreate = setAppLanguageUseCase(language)
        _uiState.update { it.copy(language = language) }
        if (needsRecreate) _effects.tryEmit(SettingsEffect.Recreate)
    }

    private fun focusRow(row: SettingsRow) {
        _uiState.update { it.copy(rowIndex = row.ordinal) }
    }

    private fun moveRow(delta: Int) {
        _uiState.update {
            it.copy(rowIndex = (it.rowIndex + delta).coerceIn(ZERO, SettingsRow.entries.lastIndex))
        }
    }
}
