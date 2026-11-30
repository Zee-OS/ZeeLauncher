package com.zeelauncher.feature_performance.component

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.TextUnit
import com.zeelauncher.core_common.constant.DASH
import com.zeelauncher.core_common.constant.ONE
import com.zeelauncher.core_common.constant.ONE_FLOAT
import com.zeelauncher.core_designsystem.icon.ZeeCloseIcon
import com.zeelauncher.core_designsystem.modifier.hardShadow
import com.zeelauncher.core_designsystem.theme.ZeeDimens
import com.zeelauncher.core_designsystem.theme.ZeeLauncherTheme
import com.zeelauncher.core_designsystem.theme.ZeeTheme
import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.PerformanceMetrics
import com.zeelauncher.feature_performance.R
import com.zeelauncher.feature_performance.attr.PerformanceFeatureAttribute
import kotlin.math.roundToInt

@Composable
internal fun PerformanceOverlayContent(
    scale: Float,
    mode: OverlayMode,
    metrics: PerformanceMetrics?,
) {
    val density = LocalDensity.current
    CompositionLocalProvider(LocalDensity provides Density(density.density * scale, ONE_FLOAT)) {
        ZeeLauncherTheme {
            Box {
                PerformanceOverlayPanel(
                    mode = mode,
                    metrics = metrics,
                    modifier = Modifier.padding(
                        top = PerformanceFeatureAttribute.Panel.CloseBadgeHalf,
                        end = PerformanceFeatureAttribute.Panel.CloseBadgeHalf,
                    ),
                )
                if (mode == OverlayMode.Expanded) {
                    CloseBadge(
                        Modifier
                            .align(Alignment.TopEnd)
                            .offset(x = -ZeeDimens.ShadowMedium),
                    )
                }
            }
        }
    }
}

@Composable
private fun PerformanceOverlayPanel(
    mode: OverlayMode,
    metrics: PerformanceMetrics?,
    modifier: Modifier = Modifier,
) {
    val colors = ZeeTheme.colors
    Box(
        modifier
            .padding(end = ZeeDimens.ShadowMedium, bottom = ZeeDimens.ShadowMedium)
            .hardShadow(ZeeDimens.ShadowMedium, colors.shadow)
            .background(colors.background)
            .border(ZeeDimens.BorderThin, colors.content),
    ) {
        when (mode) {
            OverlayMode.Expanded -> ExpandedContent(metrics)
            OverlayMode.Minimized -> MinimizedContent(metrics)
        }
    }
}

@Composable
private fun CloseBadge(modifier: Modifier = Modifier) {
    val colors = ZeeTheme.colors
    Box(
        modifier = modifier
            .size(PerformanceFeatureAttribute.Panel.CloseBadgeSize)
            .hardShadow(ZeeDimens.ShadowSmall, colors.onAccent)
            .background(colors.accent)
            .border(ZeeDimens.BorderThin, colors.content),
        contentAlignment = Alignment.Center,
    ) {
        ZeeCloseIcon(
            modifier = Modifier.size(PerformanceFeatureAttribute.Panel.CloseIconSize),
            color = colors.onAccent,
        )
    }
}

@Composable
private fun ExpandedContent(metrics: PerformanceMetrics?) {
    Column(
        modifier = Modifier
            .width(PerformanceFeatureAttribute.Panel.ExpandedWidth)
            .padding(
                horizontal = PerformanceFeatureAttribute.Panel.ExpandedPaddingHorizontal,
                vertical = PerformanceFeatureAttribute.Panel.ExpandedPaddingVertical,
            ),
        verticalArrangement = Arrangement.spacedBy(PerformanceFeatureAttribute.Panel.RowSpacing),
    ) {
        MetricRow(R.string.performance_label_temp, metrics?.batteryTemperatureCelsius?.let { temperatureText(it) })
        metrics?.cpuTemperatureCelsius?.let { MetricRow(R.string.performance_label_cpu, temperatureText(it)) }
        MetricRow(
            R.string.performance_label_bat,
            metrics?.batteryPercent?.let { stringResource(R.string.performance_value_percent, it) },
        )
        MetricRow(R.string.performance_label_ram, metrics?.ramUsedBytes?.let { ramText(it) })
        metrics?.fps?.let { MetricRow(R.string.performance_label_fps, it.toString(), isHighlighted = true) }
    }
}

@Composable
private fun MinimizedContent(metrics: PerformanceMetrics?) {
    val fps = metrics?.fps
    val labelRes = if (fps != null) R.string.performance_label_fps else R.string.performance_label_temp
    val value = fps?.toString() ?: metrics?.batteryTemperatureCelsius?.let { temperatureText(it) }
    Column(
        modifier = Modifier
            .widthIn(min = PerformanceFeatureAttribute.Panel.MinimizedMinWidth)
            .padding(PerformanceFeatureAttribute.Panel.MinimizedPadding),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        MetricLabel(labelRes)
        MetricValue(
            value = value,
            fontSize = PerformanceFeatureAttribute.Panel.MinimizedValueTextSize,
            isHighlighted = true,
        )
    }
}

@Composable
private fun MetricRow(
    @StringRes labelRes: Int,
    value: String?,
    isHighlighted: Boolean = false,
) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Box(Modifier.weight(ONE_FLOAT)) {
            MetricLabel(labelRes)
        }
        MetricValue(
            value = value,
            fontSize = if (isHighlighted) {
                PerformanceFeatureAttribute.Panel.FpsTextSize
            } else {
                PerformanceFeatureAttribute.Panel.ValueTextSize
            },
            isHighlighted = isHighlighted,
        )
    }
}

@Composable
private fun MetricLabel(@StringRes labelRes: Int) {
    Text(
        text = stringResource(labelRes),
        style = ZeeTheme.typography.label.copy(fontSize = PerformanceFeatureAttribute.Panel.LabelTextSize),
        color = ZeeTheme.colors.contentSecondary,
        maxLines = ONE,
    )
}

@Composable
private fun MetricValue(
    value: String?,
    fontSize: TextUnit,
    isHighlighted: Boolean,
) {
    Text(
        text = value ?: DASH,
        style = ZeeTheme.typography.status.copy(fontSize = fontSize),
        color = if (isHighlighted) ZeeTheme.colors.accent else ZeeTheme.colors.title,
        maxLines = ONE,
    )
}

@Composable
private fun temperatureText(celsius: Float): String =
    stringResource(R.string.performance_value_temperature, celsius.roundToInt())

@Composable
private fun ramText(bytes: Long): String =
    stringResource(R.string.performance_value_ram, bytes / PerformanceFeatureAttribute.Metrics.BYTES_PER_GIGABYTE)
