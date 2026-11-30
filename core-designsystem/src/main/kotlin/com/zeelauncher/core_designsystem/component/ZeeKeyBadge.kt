package com.zeelauncher.core_designsystem.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import com.zeelauncher.core_common.constant.ONE
import com.zeelauncher.core_designsystem.R
import com.zeelauncher.core_designsystem.icon.ZeePlayStationSymbol
import com.zeelauncher.core_designsystem.icon.ZeePlayStationSymbolIcon
import com.zeelauncher.core_designsystem.modifier.hardShadow
import com.zeelauncher.core_designsystem.theme.Dimen
import com.zeelauncher.core_designsystem.theme.ZeeDimens
import com.zeelauncher.core_designsystem.theme.ZeeTheme
import com.zeelauncher.core_model.input.ButtonLayout

@Composable
fun ZeeKeyBadge(
    key: ZeeControllerKey,
    modifier: Modifier = Modifier,
    minWidth: Dp = ZeeDimens.BadgeSize,
) {
    val colors = ZeeTheme.colors
    val symbol = key.playStationSymbol().takeIf { LocalZeeButtonLayout.current == ButtonLayout.PlayStation }
    Box(
        modifier
            .hardShadow(ZeeDimens.ShadowSmall, colors.shadow)
            .background(colors.content)
            .border(ZeeDimens.BorderThin, colors.content)
            .defaultMinSize(minWidth = minWidth)
            .height(ZeeDimens.BadgeSize)
            .padding(horizontal = Dimen.Dp8),
        contentAlignment = Alignment.Center,
    ) {
        if (symbol != null) {
            ZeePlayStationSymbolIcon(symbol = symbol, color = colors.onAccent)
        } else {
            Text(
                text = stringResource(key.labelRes(LocalZeeButtonLayout.current)),
                style = ZeeTheme.typography.badge,
                color = colors.onAccent,
                maxLines = ONE,
            )
        }
    }
}

private fun ZeeControllerKey.playStationSymbol(): ZeePlayStationSymbol? = when (this) {
    ZeeControllerKey.A -> ZeePlayStationSymbol.Cross
    ZeeControllerKey.B -> ZeePlayStationSymbol.Circle
    ZeeControllerKey.X -> ZeePlayStationSymbol.Square
    ZeeControllerKey.Y -> ZeePlayStationSymbol.Triangle
    ZeeControllerKey.L1, ZeeControllerKey.R1 -> null
}

private fun ZeeControllerKey.labelRes(layout: ButtonLayout): Int = when (this) {
    ZeeControllerKey.A -> R.string.zee_key_a
    ZeeControllerKey.B -> R.string.zee_key_b
    ZeeControllerKey.X -> R.string.zee_key_x
    ZeeControllerKey.Y -> R.string.zee_key_y
    ZeeControllerKey.L1 -> if (layout == ButtonLayout.PlayStation) R.string.zee_key_l1 else R.string.zee_key_lb
    ZeeControllerKey.R1 -> if (layout == ButtonLayout.PlayStation) R.string.zee_key_r1 else R.string.zee_key_rb
}
