package com.zeelauncher.feature_settings.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import com.zeelauncher.core_common.constant.ONE
import com.zeelauncher.core_designsystem.component.ZeeButton
import com.zeelauncher.core_designsystem.component.ZeeButtonHint
import com.zeelauncher.core_designsystem.component.ZeeButtonVariant
import com.zeelauncher.core_designsystem.component.ZeeControllerKey
import com.zeelauncher.core_designsystem.component.ZeeHintRow
import com.zeelauncher.core_designsystem.theme.ZeeTheme
import com.zeelauncher.feature_settings.R
import com.zeelauncher.feature_settings.attr.SettingsFeatureAttribute

@Composable
internal fun OverlayPermissionDialogContent(
    onContinueClick: () -> Unit,
    onCancelClick: () -> Unit,
) {
    val colors = ZeeTheme.colors
    val continueLabel = stringResource(R.string.settings_overlay_dialog_continue)
    val cancelLabel = stringResource(R.string.settings_overlay_dialog_cancel)
    Column(Modifier.width(SettingsFeatureAttribute.OverlayDialog.Width)) {
        Text(
            text = stringResource(R.string.settings_overlay_dialog_title),
            style = ZeeTheme.typography.headline,
            color = colors.title,
            maxLines = ONE,
        )
        Spacer(Modifier.height(SettingsFeatureAttribute.OverlayDialog.TitleSpacing))
        Text(
            text = stringResource(R.string.settings_overlay_dialog_body),
            style = ZeeTheme.typography.body,
            color = colors.hint,
        )
        Spacer(Modifier.height(SettingsFeatureAttribute.OverlayDialog.ButtonsSpacing))
        Row(horizontalArrangement = Arrangement.spacedBy(SettingsFeatureAttribute.OverlayDialog.ButtonGap)) {
            ZeeButton(label = continueLabel, onClick = onContinueClick)
            ZeeButton(label = cancelLabel, onClick = onCancelClick, variant = ZeeButtonVariant.Secondary)
        }
        Spacer(Modifier.height(SettingsFeatureAttribute.OverlayDialog.HintSpacing))
        ZeeHintRow(
            listOf(
                ZeeButtonHint(ZeeControllerKey.A, continueLabel),
                ZeeButtonHint(ZeeControllerKey.B, cancelLabel),
            ),
        )
    }
}
