package com.zeelauncher.core_data.di

import com.zeelauncher.core_data.datasource.InstalledAppsDataSource
import com.zeelauncher.core_data.datasource.InstalledAppsDataSourceImpl
import com.zeelauncher.core_data.datasource.LibraryLocalDataSource
import com.zeelauncher.core_data.datasource.LibraryLocalDataSourceImpl
import com.zeelauncher.core_data.datasource.PerformanceOverlayLocalDataSource
import com.zeelauncher.core_data.datasource.PerformanceOverlayLocalDataSourceImpl
import com.zeelauncher.core_data.datasource.SettingsLocalDataSource
import com.zeelauncher.core_data.datasource.SettingsLocalDataSourceImpl
import com.zeelauncher.core_data.repository.InstalledAppsRepository
import com.zeelauncher.core_data.repository.InstalledAppsRepositoryImpl
import com.zeelauncher.core_data.repository.LibraryRepository
import com.zeelauncher.core_data.repository.LibraryRepositoryImpl
import com.zeelauncher.core_data.repository.PerformanceOverlayRepository
import com.zeelauncher.core_data.repository.PerformanceOverlayRepositoryImpl
import com.zeelauncher.core_data.repository.SettingsRepository
import com.zeelauncher.core_data.repository.SettingsRepositoryImpl
import com.zeelauncher.core_data.usecase.AddGameToLibraryUseCase
import com.zeelauncher.core_data.usecase.AddGameToLibraryUseCaseImpl
import com.zeelauncher.core_data.usecase.GetAppLanguageUseCase
import com.zeelauncher.core_data.usecase.GetAppLanguageUseCaseImpl
import com.zeelauncher.core_data.usecase.GetAppVersionUseCase
import com.zeelauncher.core_data.usecase.GetAppVersionUseCaseImpl
import com.zeelauncher.core_data.usecase.GetImportableAppsUseCase
import com.zeelauncher.core_data.usecase.GetImportableAppsUseCaseImpl
import com.zeelauncher.core_data.usecase.GetLauncherVersionUseCase
import com.zeelauncher.core_data.usecase.GetLauncherVersionUseCaseImpl
import com.zeelauncher.core_data.usecase.HasOverlayPermissionUseCase
import com.zeelauncher.core_data.usecase.HasOverlayPermissionUseCaseImpl
import com.zeelauncher.core_data.usecase.HasUsageAccessUseCase
import com.zeelauncher.core_data.usecase.HasUsageAccessUseCaseImpl
import com.zeelauncher.core_data.usecase.HidePerformanceOverlayUseCase
import com.zeelauncher.core_data.usecase.HidePerformanceOverlayUseCaseImpl
import com.zeelauncher.core_data.usecase.IsDefaultLauncherUseCase
import com.zeelauncher.core_data.usecase.IsDefaultLauncherUseCaseImpl
import com.zeelauncher.core_data.usecase.LaunchAppUseCase
import com.zeelauncher.core_data.usecase.LaunchAppUseCaseImpl
import com.zeelauncher.core_data.usecase.LaunchGameUseCase
import com.zeelauncher.core_data.usecase.LaunchGameUseCaseImpl
import com.zeelauncher.core_data.usecase.ObserveButtonLayoutUseCase
import com.zeelauncher.core_data.usecase.ObserveButtonLayoutUseCaseImpl
import com.zeelauncher.core_data.usecase.ObserveGameInForegroundUseCase
import com.zeelauncher.core_data.usecase.ObserveGameInForegroundUseCaseImpl
import com.zeelauncher.core_data.usecase.ObserveInstalledAppsUseCase
import com.zeelauncher.core_data.usecase.ObserveInstalledAppsUseCaseImpl
import com.zeelauncher.core_data.usecase.ObserveLibrarySyncResultsUseCase
import com.zeelauncher.core_data.usecase.ObserveLibrarySyncResultsUseCaseImpl
import com.zeelauncher.core_data.usecase.ObserveLibraryUseCase
import com.zeelauncher.core_data.usecase.ObserveLibraryUseCaseImpl
import com.zeelauncher.core_data.usecase.ObservePerformanceMetricsUseCase
import com.zeelauncher.core_data.usecase.ObservePerformanceMetricsUseCaseImpl
import com.zeelauncher.core_data.usecase.ObservePerformanceOverlayEnabledUseCase
import com.zeelauncher.core_data.usecase.ObservePerformanceOverlayEnabledUseCaseImpl
import com.zeelauncher.core_data.usecase.ObservePerformanceOverlayLayoutUseCase
import com.zeelauncher.core_data.usecase.ObservePerformanceOverlayLayoutUseCaseImpl
import com.zeelauncher.core_data.usecase.ObserveSoundEnabledUseCase
import com.zeelauncher.core_data.usecase.ObserveSoundEnabledUseCaseImpl
import com.zeelauncher.core_data.usecase.RemoveGameFromLibraryUseCase
import com.zeelauncher.core_data.usecase.RemoveGameFromLibraryUseCaseImpl
import com.zeelauncher.core_data.usecase.SetAppLanguageUseCase
import com.zeelauncher.core_data.usecase.SetAppLanguageUseCaseImpl
import com.zeelauncher.core_data.usecase.SetButtonLayoutUseCase
import com.zeelauncher.core_data.usecase.SetButtonLayoutUseCaseImpl
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayEnabledUseCase
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayEnabledUseCaseImpl
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayModeUseCase
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayModeUseCaseImpl
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayPositionUseCase
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayPositionUseCaseImpl
import com.zeelauncher.core_data.usecase.SetSoundEnabledUseCase
import com.zeelauncher.core_data.usecase.SetSoundEnabledUseCaseImpl
import com.zeelauncher.core_data.usecase.SyncLibraryUseCase
import com.zeelauncher.core_data.usecase.SyncLibraryUseCaseImpl
import com.zeelauncher.core_data.usecase.UninstallAppUseCase
import com.zeelauncher.core_data.usecase.UninstallAppUseCaseImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
internal abstract class DataModule {

    @Binds
    abstract fun bindsLibraryLocalDataSource(impl: LibraryLocalDataSourceImpl): LibraryLocalDataSource

    @Binds
    abstract fun bindsInstalledAppsDataSource(impl: InstalledAppsDataSourceImpl): InstalledAppsDataSource

    @Binds
    abstract fun bindsLibraryRepository(impl: LibraryRepositoryImpl): LibraryRepository

    @Binds
    abstract fun bindsInstalledAppsRepository(impl: InstalledAppsRepositoryImpl): InstalledAppsRepository

    @Binds
    abstract fun bindsObserveLibraryUseCase(impl: ObserveLibraryUseCaseImpl): ObserveLibraryUseCase

    @Binds
    abstract fun bindsObserveLibrarySyncResultsUseCase(
        impl: ObserveLibrarySyncResultsUseCaseImpl,
    ): ObserveLibrarySyncResultsUseCase

    @Binds
    abstract fun bindsSyncLibraryUseCase(impl: SyncLibraryUseCaseImpl): SyncLibraryUseCase

    @Binds
    abstract fun bindsLaunchGameUseCase(impl: LaunchGameUseCaseImpl): LaunchGameUseCase

    @Binds
    abstract fun bindsGetImportableAppsUseCase(impl: GetImportableAppsUseCaseImpl): GetImportableAppsUseCase

    @Binds
    abstract fun bindsAddGameToLibraryUseCase(impl: AddGameToLibraryUseCaseImpl): AddGameToLibraryUseCase

    @Binds
    abstract fun bindsRemoveGameFromLibraryUseCase(
        impl: RemoveGameFromLibraryUseCaseImpl,
    ): RemoveGameFromLibraryUseCase

    @Binds
    abstract fun bindsGetAppVersionUseCase(impl: GetAppVersionUseCaseImpl): GetAppVersionUseCase

    @Binds
    abstract fun bindsUninstallAppUseCase(impl: UninstallAppUseCaseImpl): UninstallAppUseCase

    @Binds
    abstract fun bindsObserveInstalledAppsUseCase(impl: ObserveInstalledAppsUseCaseImpl): ObserveInstalledAppsUseCase

    @Binds
    abstract fun bindsLaunchAppUseCase(impl: LaunchAppUseCaseImpl): LaunchAppUseCase

    @Binds
    abstract fun bindsSettingsLocalDataSource(impl: SettingsLocalDataSourceImpl): SettingsLocalDataSource

    @Binds
    abstract fun bindsSettingsRepository(impl: SettingsRepositoryImpl): SettingsRepository

    @Binds
    abstract fun bindsGetAppLanguageUseCase(impl: GetAppLanguageUseCaseImpl): GetAppLanguageUseCase

    @Binds
    abstract fun bindsGetLauncherVersionUseCase(impl: GetLauncherVersionUseCaseImpl): GetLauncherVersionUseCase

    @Binds
    abstract fun bindsIsDefaultLauncherUseCase(impl: IsDefaultLauncherUseCaseImpl): IsDefaultLauncherUseCase

    @Binds
    abstract fun bindsObserveSoundEnabledUseCase(impl: ObserveSoundEnabledUseCaseImpl): ObserveSoundEnabledUseCase

    @Binds
    abstract fun bindsSetAppLanguageUseCase(impl: SetAppLanguageUseCaseImpl): SetAppLanguageUseCase

    @Binds
    abstract fun bindsSetSoundEnabledUseCase(impl: SetSoundEnabledUseCaseImpl): SetSoundEnabledUseCase

    @Binds
    abstract fun bindsObserveButtonLayoutUseCase(impl: ObserveButtonLayoutUseCaseImpl): ObserveButtonLayoutUseCase

    @Binds
    abstract fun bindsSetButtonLayoutUseCase(impl: SetButtonLayoutUseCaseImpl): SetButtonLayoutUseCase

    @Binds
    abstract fun bindsPerformanceOverlayLocalDataSource(
        impl: PerformanceOverlayLocalDataSourceImpl,
    ): PerformanceOverlayLocalDataSource

    @Binds
    abstract fun bindsPerformanceOverlayRepository(impl: PerformanceOverlayRepositoryImpl): PerformanceOverlayRepository

    @Binds
    abstract fun bindsObservePerformanceOverlayEnabledUseCase(
        impl: ObservePerformanceOverlayEnabledUseCaseImpl,
    ): ObservePerformanceOverlayEnabledUseCase

    @Binds
    abstract fun bindsSetPerformanceOverlayEnabledUseCase(
        impl: SetPerformanceOverlayEnabledUseCaseImpl,
    ): SetPerformanceOverlayEnabledUseCase

    @Binds
    abstract fun bindsHasOverlayPermissionUseCase(impl: HasOverlayPermissionUseCaseImpl): HasOverlayPermissionUseCase

    @Binds
    abstract fun bindsObservePerformanceOverlayLayoutUseCase(
        impl: ObservePerformanceOverlayLayoutUseCaseImpl,
    ): ObservePerformanceOverlayLayoutUseCase

    @Binds
    abstract fun bindsSetPerformanceOverlayModeUseCase(
        impl: SetPerformanceOverlayModeUseCaseImpl,
    ): SetPerformanceOverlayModeUseCase

    @Binds
    abstract fun bindsSetPerformanceOverlayPositionUseCase(
        impl: SetPerformanceOverlayPositionUseCaseImpl,
    ): SetPerformanceOverlayPositionUseCase

    @Binds
    abstract fun bindsObservePerformanceMetricsUseCase(
        impl: ObservePerformanceMetricsUseCaseImpl,
    ): ObservePerformanceMetricsUseCase

    @Binds
    abstract fun bindsHidePerformanceOverlayUseCase(
        impl: HidePerformanceOverlayUseCaseImpl,
    ): HidePerformanceOverlayUseCase

    @Binds
    abstract fun bindsHasUsageAccessUseCase(impl: HasUsageAccessUseCaseImpl): HasUsageAccessUseCase

    @Binds
    abstract fun bindsObserveGameInForegroundUseCase(
        impl: ObserveGameInForegroundUseCaseImpl,
    ): ObserveGameInForegroundUseCase
}
