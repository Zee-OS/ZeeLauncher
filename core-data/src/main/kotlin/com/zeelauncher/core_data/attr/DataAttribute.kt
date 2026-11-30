package com.zeelauncher.core_data.attr

import com.zeelauncher.core_common.constant.ONE_SECOND_MILLIS
import com.zeelauncher.core_model.input.ButtonLayout
import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.PerformanceOverlayLayout

internal object DataAttribute {

    object LibraryRepository {
        const val SYNC_RESULT_BUFFER_CAPACITY = 4
    }

    object Settings {
        val DefaultButtonLayout = ButtonLayout.Xbox
        const val DEFAULT_SOUND_ENABLED = true
    }

    object PerformanceOverlay {
        const val DEFAULT_ENABLED = false
        const val METRICS_INTERVAL_MILLIS = ONE_SECOND_MILLIS
        const val FOREGROUND_CHECK_INTERVAL_MILLIS = ONE_SECOND_MILLIS
        val DefaultMode = OverlayMode.Expanded
        val DefaultLayout = PerformanceOverlayLayout(mode = DefaultMode, position = null)
    }
}
