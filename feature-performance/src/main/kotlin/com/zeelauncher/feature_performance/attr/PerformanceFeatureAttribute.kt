package com.zeelauncher.feature_performance.attr

import com.zeelauncher.core_designsystem.theme.Dimen
import com.zeelauncher.core_designsystem.theme.TextDimen

internal object PerformanceFeatureAttribute {

    object Service {
        const val NOTIFICATION_ID = 1001
        const val CHANNEL_ID = "performance_overlay"
        const val EXTRA_PACKAGE_NAME = "com.zeelauncher.feature_performance.extra.PACKAGE_NAME"
        const val ACTION_CLOSE = "com.zeelauncher.feature_performance.action.CLOSE"
        const val CONTENT_REQUEST_CODE = 0
        const val CLOSE_REQUEST_CODE = 1
        const val AWAY_TIMEOUT_MILLIS = 60_000L
    }

    object Window {
        val Margin = Dimen.Dp48
        val EdgeInset = Dimen.Dp12
    }

    object Panel {
        val ExpandedWidth = Dimen.Dp200
        val ExpandedPaddingHorizontal = Dimen.Dp18
        val ExpandedPaddingVertical = Dimen.Dp14
        val RowSpacing = Dimen.Dp8
        val MinimizedMinWidth = Dimen.Dp88
        val MinimizedPadding = Dimen.Dp12
        val LabelTextSize = TextDimen.Sp14
        val ValueTextSize = TextDimen.Sp20
        val FpsTextSize = TextDimen.Sp26
        val MinimizedValueTextSize = TextDimen.Sp34
        val CloseBadgeSize = Dimen.Dp28
        val CloseBadgeHalf = Dimen.Dp14
        val CloseIconSize = Dimen.Dp16
    }

    object Metrics {
        const val BYTES_PER_GIGABYTE = 1_073_741_824f
    }
}
