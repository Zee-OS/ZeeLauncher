package com.zeelauncher.feature_performance.di

import com.zeelauncher.core_performance.PerformanceOverlayController
import com.zeelauncher.feature_performance.controller.ServicePerformanceOverlayController
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class PerformanceFeatureModule {

    @Binds
    abstract fun bindsPerformanceOverlayController(
        impl: ServicePerformanceOverlayController,
    ): PerformanceOverlayController
}
