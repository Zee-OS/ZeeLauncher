package com.zeelauncher.core_performance

import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.os.BatteryManager
import com.zeelauncher.core_common.constant.MINUS_ONE
import com.zeelauncher.core_common.constant.ONE_HUNDRED
import com.zeelauncher.core_common.constant.ZERO
import com.zeelauncher.core_model.performance.PerformanceMetrics
import com.zeelauncher.core_performance.attr.PerformanceAttribute
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

internal class SystemPerformanceMetricsSource @Inject constructor(
    @param:ApplicationContext private val context: Context,
) : PerformanceMetricsSource {

    private val activityManager = context.getSystemService(ActivityManager::class.java)

    override fun read(): PerformanceMetrics {
        val battery = context.registerReceiver(null, IntentFilter(Intent.ACTION_BATTERY_CHANGED))
        return PerformanceMetrics(
            batteryTemperatureCelsius = battery?.temperatureCelsius(),
            batteryPercent = battery?.percent(),
            ramUsedBytes = usedRamBytes(),
        )
    }

    private fun Intent.temperatureCelsius(): Float? {
        val tenths = getIntExtra(BatteryManager.EXTRA_TEMPERATURE, Int.MIN_VALUE)
        return if (tenths == Int.MIN_VALUE) null else tenths / PerformanceAttribute.Metrics.TEMPERATURE_DIVISOR
    }

    private fun Intent.percent(): Int? {
        val level = getIntExtra(BatteryManager.EXTRA_LEVEL, MINUS_ONE)
        val scale = getIntExtra(BatteryManager.EXTRA_SCALE, MINUS_ONE)
        if (level < ZERO || scale <= ZERO) return null
        return (level * ONE_HUNDRED / scale).coerceIn(ZERO, ONE_HUNDRED)
    }

    private fun usedRamBytes(): Long? {
        val manager = activityManager ?: return null
        val memoryInfo = ActivityManager.MemoryInfo()
        manager.getMemoryInfo(memoryInfo)
        return memoryInfo.totalMem - memoryInfo.availMem
    }
}
