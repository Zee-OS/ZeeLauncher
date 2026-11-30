package com.zeelauncher.feature_performance.window

import android.content.Context
import android.graphics.PixelFormat
import android.view.Gravity
import android.view.View
import android.view.WindowManager
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.ComposeView
import androidx.lifecycle.setViewTreeLifecycleOwner
import androidx.savedstate.setViewTreeSavedStateRegistryOwner
import com.zeelauncher.core_common.constant.ZERO
import com.zeelauncher.core_model.performance.OverlayPosition
import kotlin.math.roundToInt

internal class PerformanceOverlayWindow(
    context: Context,
    lifecycleOwner: OverlayLifecycleOwner,
    private val edgeInset: Int,
    private val closeBadgeSize: Int,
    private val closeBadgeEndOffset: Int,
    private val onPositionChange: (OverlayPosition) -> Unit,
    private val onOverlayTap: (isOnCloseBadge: Boolean) -> Unit,
    content: @Composable () -> Unit,
) : OverlayTouchLayout.Callbacks {

    private val windowManager = requireNotNull(context.getSystemService(WindowManager::class.java))
    private val root = OverlayTouchLayout(context, this)
    private val params = WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN,
        PixelFormat.TRANSLUCENT,
    ).apply {
        gravity = Gravity.TOP or Gravity.START
        layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_ALWAYS
    }
    private var dragStartX = ZERO
    private var dragStartY = ZERO

    init {
        root.setViewTreeLifecycleOwner(lifecycleOwner)
        root.setViewTreeSavedStateRegistryOwner(lifecycleOwner)
        root.addView(ComposeView(context).apply { setContent(content) })
        root.addOnLayoutChangeListener { _, _, _, _, _, _, _, _, _ ->
            root.post { moveTo(params.x, params.y) }
        }
    }

    fun attach(position: OverlayPosition) {
        if (root.isAttachedToWindow) return
        params.x = position.x
        params.y = position.y
        windowManager.addView(root, params)
    }

    fun setVisible(visible: Boolean) {
        root.visibility = if (visible) View.VISIBLE else View.GONE
    }

    fun detach() {
        if (root.isAttachedToWindow) windowManager.removeViewImmediate(root)
    }

    override fun onDragStart() {
        dragStartX = params.x
        dragStartY = params.y
    }

    override fun onDrag(deltaX: Float, deltaY: Float) {
        moveTo(dragStartX + deltaX.roundToInt(), dragStartY + deltaY.roundToInt())
    }

    override fun onDragEnd() {
        onPositionChange(OverlayPosition(params.x, params.y))
    }

    override fun onTap(x: Float, y: Float) {
        val badgeEnd = root.width - closeBadgeEndOffset
        val isOnCloseBadge = x >= badgeEnd - closeBadgeSize && x <= badgeEnd && y <= closeBadgeSize
        onOverlayTap(isOnCloseBadge)
    }

    private fun moveTo(x: Int, y: Int) {
        if (!root.isAttachedToWindow) return
        val bounds = windowManager.currentWindowMetrics.bounds
        val targetX = x.coerceIn(edgeInset, (bounds.width() - root.width - edgeInset).coerceAtLeast(edgeInset))
        val targetY = y.coerceIn(edgeInset, (bounds.height() - root.height - edgeInset).coerceAtLeast(edgeInset))
        if (targetX == params.x && targetY == params.y) return
        params.x = targetX
        params.y = targetY
        windowManager.updateViewLayout(root, params)
    }
}
