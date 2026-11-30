package com.zeelauncher.feature_performance.window

import android.content.Context
import android.view.WindowManager
import androidx.compose.ui.unit.Dp
import com.zeelauncher.core_designsystem.theme.ZeeDimens
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

internal fun Context.overlayCanvasScale(): Float {
    val bounds = requireNotNull(getSystemService(WindowManager::class.java)).maximumWindowMetrics.bounds
    val density = resources.displayMetrics.density
    val longSide = max(bounds.width(), bounds.height()) / density
    val shortSide = min(bounds.width(), bounds.height()) / density
    return min(longSide / ZeeDimens.DesignWidth.value, shortSide / ZeeDimens.DesignHeight.value)
}

internal fun Context.canvasDpToPx(dp: Dp, scale: Float): Int =
    (dp.value * resources.displayMetrics.density * scale).roundToInt()
