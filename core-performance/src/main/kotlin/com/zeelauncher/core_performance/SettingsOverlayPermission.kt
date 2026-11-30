package com.zeelauncher.core_performance

import android.content.Context
import android.provider.Settings
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

internal class SettingsOverlayPermission @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : OverlayPermission {

    override fun canDrawOverlays(): Boolean = Settings.canDrawOverlays(context)
}
