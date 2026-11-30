package com.zeelauncher.feature_performance.window

import android.annotation.SuppressLint
import android.content.Context
import android.view.MotionEvent
import android.view.ViewConfiguration
import android.widget.FrameLayout
import com.zeelauncher.core_common.constant.ZERO_FLOAT
import kotlin.math.hypot

@SuppressLint("ViewConstructor")
internal class OverlayTouchLayout(
    context: Context,
    private val callbacks: Callbacks,
) : FrameLayout(context) {

    interface Callbacks {
        fun onDragStart()

        fun onDrag(deltaX: Float, deltaY: Float)

        fun onDragEnd()

        fun onTap(x: Float, y: Float)
    }

    private val touchSlop = ViewConfiguration.get(context).scaledTouchSlop
    private var downX = ZERO_FLOAT
    private var downY = ZERO_FLOAT
    private var tapX = ZERO_FLOAT
    private var tapY = ZERO_FLOAT
    private var isDragging = false

    override fun onInterceptTouchEvent(event: MotionEvent): Boolean = true

    override fun onTouchEvent(event: MotionEvent): Boolean {
        when (event.actionMasked) {
            MotionEvent.ACTION_DOWN -> {
                downX = event.rawX
                downY = event.rawY
                tapX = event.x
                tapY = event.y
                isDragging = false
            }
            MotionEvent.ACTION_MOVE -> {
                val deltaX = event.rawX - downX
                val deltaY = event.rawY - downY
                if (!isDragging && hypot(deltaX, deltaY) > touchSlop) {
                    isDragging = true
                    callbacks.onDragStart()
                }
                if (isDragging) callbacks.onDrag(deltaX, deltaY)
            }
            MotionEvent.ACTION_UP -> if (isDragging) callbacks.onDragEnd() else performClick()
            MotionEvent.ACTION_CANCEL -> if (isDragging) callbacks.onDragEnd()
        }
        return true
    }

    override fun performClick(): Boolean {
        super.performClick()
        callbacks.onTap(tapX, tapY)
        return true
    }
}
