package com.zeelauncher.feature_performance.service

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.drawable.Icon
import android.os.Build
import com.zeelauncher.feature_performance.R
import com.zeelauncher.feature_performance.attr.PerformanceFeatureAttribute

internal fun Service.startOverlayForeground() {
    val manager = getSystemService(NotificationManager::class.java)
    manager?.createNotificationChannel(
        NotificationChannel(
            PerformanceFeatureAttribute.Service.CHANNEL_ID,
            getString(R.string.performance_notification_channel),
            NotificationManager.IMPORTANCE_LOW,
        ),
    )
    val notification = Notification.Builder(this, PerformanceFeatureAttribute.Service.CHANNEL_ID)
        .setSmallIcon(R.drawable.ic_performance_notification)
        .setContentTitle(getString(R.string.performance_notification_title))
        .setContentText(getString(R.string.performance_notification_text))
        .setOngoing(true)
        .setContentIntent(launcherPendingIntent())
        .addAction(closeAction())
        .build()
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
        startForeground(
            PerformanceFeatureAttribute.Service.NOTIFICATION_ID,
            notification,
            ServiceInfo.FOREGROUND_SERVICE_TYPE_SPECIAL_USE,
        )
    } else {
        startForeground(PerformanceFeatureAttribute.Service.NOTIFICATION_ID, notification)
    }
}

private fun Context.launcherPendingIntent(): PendingIntent? {
    val intent = packageManager.getLaunchIntentForPackage(packageName) ?: return null
    return PendingIntent.getActivity(
        this,
        PerformanceFeatureAttribute.Service.CONTENT_REQUEST_CODE,
        intent,
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
    )
}

private fun Service.closeAction(): Notification.Action {
    val intent = Intent(this, javaClass).setAction(PerformanceFeatureAttribute.Service.ACTION_CLOSE)
    val pendingIntent = PendingIntent.getService(
        this,
        PerformanceFeatureAttribute.Service.CLOSE_REQUEST_CODE,
        intent,
        PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT,
    )
    return Notification.Action.Builder(
        Icon.createWithResource(this, R.drawable.ic_performance_notification),
        getString(R.string.performance_notification_close),
        pendingIntent,
    ).build()
}
