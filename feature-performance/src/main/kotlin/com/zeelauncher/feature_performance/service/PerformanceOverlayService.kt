package com.zeelauncher.feature_performance.service

import android.app.Service
import android.content.Context
import android.content.Intent
import android.hardware.display.DisplayManager
import android.os.IBinder
import android.view.Display
import android.view.WindowManager
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.lifecycleScope
import com.zeelauncher.core_data.usecase.ObserveGameInForegroundUseCase
import com.zeelauncher.core_data.usecase.ObservePerformanceMetricsUseCase
import com.zeelauncher.core_data.usecase.ObservePerformanceOverlayLayoutUseCase
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayModeUseCase
import com.zeelauncher.core_data.usecase.SetPerformanceOverlayPositionUseCase
import com.zeelauncher.core_designsystem.theme.ZeeDimens
import com.zeelauncher.core_model.performance.OverlayMode
import com.zeelauncher.core_model.performance.OverlayPosition
import com.zeelauncher.feature_performance.attr.PerformanceFeatureAttribute
import com.zeelauncher.feature_performance.component.PerformanceOverlayContent
import com.zeelauncher.feature_performance.window.OverlayLifecycleOwner
import com.zeelauncher.feature_performance.window.PerformanceOverlayWindow
import com.zeelauncher.feature_performance.window.canvasDpToPx
import com.zeelauncher.feature_performance.window.overlayCanvasScale
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class PerformanceOverlayService : Service() {

    @Inject
    lateinit var observePerformanceMetricsUseCase: ObservePerformanceMetricsUseCase

    @Inject
    lateinit var observePerformanceOverlayLayoutUseCase: ObservePerformanceOverlayLayoutUseCase

    @Inject
    lateinit var observeGameInForegroundUseCase: ObserveGameInForegroundUseCase

    @Inject
    lateinit var setPerformanceOverlayModeUseCase: SetPerformanceOverlayModeUseCase

    @Inject
    lateinit var setPerformanceOverlayPositionUseCase: SetPerformanceOverlayPositionUseCase

    private val lifecycleOwner = OverlayLifecycleOwner()
    private var overlayWindow: PerformanceOverlayWindow? = null
    private var isShowing = false

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onCreate() {
        super.onCreate()
        lifecycleOwner.create()
        startOverlayForeground()
    }

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        if (intent?.action == PerformanceFeatureAttribute.Service.ACTION_CLOSE) {
            stopSelf()
            return START_NOT_STICKY
        }
        if (!isShowing) {
            isShowing = true
            showOverlay(intent?.getStringExtra(PerformanceFeatureAttribute.Service.EXTRA_PACKAGE_NAME))
        }
        return START_NOT_STICKY
    }

    override fun onDestroy() {
        overlayWindow?.detach()
        overlayWindow = null
        lifecycleOwner.destroy()
        super.onDestroy()
    }

    private fun showOverlay(packageName: String?) {
        val windowContext = overlayWindowContext()
        val scale = windowContext.overlayCanvasScale()
        val layouts = observePerformanceOverlayLayoutUseCase()
        val metrics = observePerformanceMetricsUseCase()
        lifecycleOwner.lifecycleScope.launch {
            val initialLayout = layouts.first()
            val window = PerformanceOverlayWindow(
                context = windowContext,
                lifecycleOwner = lifecycleOwner,
                edgeInset = windowContext.canvasDpToPx(PerformanceFeatureAttribute.Window.EdgeInset, scale),
                closeBadgeSize = windowContext.canvasDpToPx(PerformanceFeatureAttribute.Panel.CloseBadgeSize, scale),
                closeBadgeEndOffset = windowContext.canvasDpToPx(ZeeDimens.ShadowMedium, scale),
                onPositionChange = ::savePosition,
                onOverlayTap = ::onOverlayTap,
            ) {
                val layout by layouts.collectAsState(initial = initialLayout)
                val currentMetrics by metrics.collectAsState(initial = null)
                PerformanceOverlayContent(scale = scale, mode = layout.mode, metrics = currentMetrics)
            }
            overlayWindow = window
            val margin = windowContext.canvasDpToPx(PerformanceFeatureAttribute.Window.Margin, scale)
            try {
                window.attach(initialLayout.position ?: OverlayPosition(margin, margin))
            } catch (exception: WindowManager.BadTokenException) {
                stopSelf()
                return@launch
            }
            if (packageName != null) followGame(window, packageName)
        }
    }

    private suspend fun followGame(window: PerformanceOverlayWindow, packageName: String) {
        observeGameInForegroundUseCase(packageName)
            .distinctUntilChanged()
            .collectLatest { isInForeground ->
                window.setVisible(isInForeground)
                if (!isInForeground) {
                    delay(PerformanceFeatureAttribute.Service.AWAY_TIMEOUT_MILLIS)
                    stopSelf()
                }
            }
    }

    private fun overlayWindowContext(): Context {
        val display = getSystemService(DisplayManager::class.java)?.getDisplay(Display.DEFAULT_DISPLAY)
            ?: return this
        return createDisplayContext(display)
            .createWindowContext(WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY, null)
    }

    private fun savePosition(position: OverlayPosition) {
        lifecycleOwner.lifecycleScope.launch { setPerformanceOverlayPositionUseCase(position) }
    }

    private fun onOverlayTap(isOnCloseBadge: Boolean) {
        lifecycleOwner.lifecycleScope.launch {
            val mode = observePerformanceOverlayLayoutUseCase().first().mode
            if (isOnCloseBadge && mode == OverlayMode.Expanded) {
                stopSelf()
            } else {
                setPerformanceOverlayModeUseCase(mode.toggled())
            }
        }
    }

    private fun OverlayMode.toggled(): OverlayMode = when (this) {
        OverlayMode.Expanded -> OverlayMode.Minimized
        OverlayMode.Minimized -> OverlayMode.Expanded
    }
}
