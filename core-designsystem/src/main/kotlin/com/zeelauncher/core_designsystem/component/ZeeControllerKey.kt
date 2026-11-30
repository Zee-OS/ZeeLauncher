package com.zeelauncher.core_designsystem.component

import androidx.compose.runtime.compositionLocalOf
import com.zeelauncher.core_model.input.ButtonLayout

enum class ZeeControllerKey { A, B, X, Y, L1, R1 }

val LocalZeeButtonLayout = compositionLocalOf { ButtonLayout.Xbox }
