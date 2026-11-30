package com.zeelauncher.core_performance

interface ForegroundAppSource {

    fun hasUsageAccess(): Boolean

    fun lastResumedPackage(beginMillis: Long, endMillis: Long): String?
}
