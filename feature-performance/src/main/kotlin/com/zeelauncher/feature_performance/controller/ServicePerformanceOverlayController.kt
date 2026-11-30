package com.zeelauncher.feature_performance.controller

import android.content.Context
import android.content.Intent
import com.zeelauncher.core_performance.PerformanceOverlayController
import com.zeelauncher.feature_performance.attr.PerformanceFeatureAttribute
import com.zeelauncher.feature_performance.service.PerformanceOverlayService
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

internal class ServicePerformanceOverlayController @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : PerformanceOverlayController {

    override fun show(packageName: String) {
        val intent = Intent(context, PerformanceOverlayService::class.java)
            .putExtra(PerformanceFeatureAttribute.Service.EXTRA_PACKAGE_NAME, packageName)
        try {
            context.startForegroundService(intent)
        } catch (exception: IllegalStateException) {
            return
        }
    }

    override fun hide() {
        context.stopService(Intent(context, PerformanceOverlayService::class.java))
    }
}
