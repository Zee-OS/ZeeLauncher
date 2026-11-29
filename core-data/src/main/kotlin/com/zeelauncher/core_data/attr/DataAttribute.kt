package com.zeelauncher.core_data.attr

import com.zeelauncher.core_model.input.ButtonLayout

internal object DataAttribute {

    object LibraryRepository {
        const val SYNC_RESULT_BUFFER_CAPACITY = 4
    }

    object Settings {
        val DefaultButtonLayout = ButtonLayout.Xbox
        const val DEFAULT_SOUND_ENABLED = true
    }
}
