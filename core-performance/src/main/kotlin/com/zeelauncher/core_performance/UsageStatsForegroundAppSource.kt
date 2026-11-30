package com.zeelauncher.core_performance

import android.Manifest
import android.app.AppOpsManager
import android.app.usage.UsageEvents
import android.app.usage.UsageStatsManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Process
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

internal class UsageStatsForegroundAppSource @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : ForegroundAppSource {

    private val usageStatsManager = context.getSystemService(UsageStatsManager::class.java)
    private val appOpsManager = context.getSystemService(AppOpsManager::class.java)

    override fun hasUsageAccess(): Boolean {
        val manager = appOpsManager ?: return false
        val mode = manager.unsafeCheckOpNoThrow(
            AppOpsManager.OPSTR_GET_USAGE_STATS,
            Process.myUid(),
            context.packageName,
        )
        return if (mode == AppOpsManager.MODE_DEFAULT) {
            context.checkSelfPermission(Manifest.permission.PACKAGE_USAGE_STATS) == PackageManager.PERMISSION_GRANTED
        } else {
            mode == AppOpsManager.MODE_ALLOWED
        }
    }

    override fun lastResumedPackage(beginMillis: Long, endMillis: Long): String? {
        val events = usageStatsManager?.queryEvents(beginMillis, endMillis) ?: return null
        val event = UsageEvents.Event()
        var lastPackage: String? = null
        while (events.hasNextEvent()) {
            events.getNextEvent(event)
            if (event.eventType == UsageEvents.Event.ACTIVITY_RESUMED) lastPackage = event.packageName
        }
        return lastPackage
    }
}
