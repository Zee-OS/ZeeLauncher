package com.zeelauncher.core_input

import android.content.Context
import android.hardware.input.InputManager
import android.os.Handler
import android.os.Looper
import android.view.InputDevice
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.platform.LocalContext

@Composable
fun ObserveControllerConnections(
    onConnected: () -> Unit,
    onDisconnected: () -> Unit,
) {
    val context = LocalContext.current
    val currentOnConnected by rememberUpdatedState(onConnected)
    val currentOnDisconnected by rememberUpdatedState(onDisconnected)

    DisposableEffect(context) {
        val inputManager = context.getSystemService(Context.INPUT_SERVICE) as InputManager
        val connected = mutableMapOf<Int, Pair<Int, Int>>()
        inputManager.inputDeviceIds.forEach { id -> id.controllerKey()?.let { connected[id] = it } }

        fun track(deviceId: Int) {
            if (deviceId in connected) return
            val key = deviceId.controllerKey() ?: return
            val isNewController = key !in connected.values
            connected[deviceId] = key
            if (isNewController) currentOnConnected()
        }

        val listener = object : InputManager.InputDeviceListener {
            override fun onInputDeviceAdded(deviceId: Int) = track(deviceId)

            override fun onInputDeviceChanged(deviceId: Int) = track(deviceId)

            override fun onInputDeviceRemoved(deviceId: Int) {
                val key = connected.remove(deviceId) ?: return
                if (key !in connected.values) currentOnDisconnected()
            }
        }
        inputManager.registerInputDeviceListener(listener, Handler(Looper.getMainLooper()))
        onDispose { inputManager.unregisterInputDeviceListener(listener) }
    }
}

private fun Int.controllerKey(): Pair<Int, Int>? {
    val device = InputDevice.getDevice(this) ?: return null
    if (!device.isExternal) return null
    val sources = device.sources
    val isController = (sources and InputDevice.SOURCE_GAMEPAD) == InputDevice.SOURCE_GAMEPAD ||
            (sources and InputDevice.SOURCE_JOYSTICK) == InputDevice.SOURCE_JOYSTICK
    return if (isController) device.vendorId to device.productId else null
}