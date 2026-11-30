package com.zeelauncher.core_performance.di

import com.zeelauncher.core_performance.ForegroundAppSource
import com.zeelauncher.core_performance.OverlayPermission
import com.zeelauncher.core_performance.PerformanceMetricsSource
import com.zeelauncher.core_performance.SettingsOverlayPermission
import com.zeelauncher.core_performance.SystemPerformanceMetricsSource
import com.zeelauncher.core_performance.UsageStatsForegroundAppSource
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class PerformanceModule {

    @Binds
    abstract fun bindsPerformanceMetricsSource(impl: SystemPerformanceMetricsSource): PerformanceMetricsSource

    @Binds
    abstract fun bindsOverlayPermission(impl: SettingsOverlayPermission): OverlayPermission

    @Binds
    abstract fun bindsForegroundAppSource(impl: UsageStatsForegroundAppSource): ForegroundAppSource
}
