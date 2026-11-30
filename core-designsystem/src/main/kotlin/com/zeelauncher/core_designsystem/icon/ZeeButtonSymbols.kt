package com.zeelauncher.core_designsystem.icon

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import com.zeelauncher.core_common.constant.TWO_FLOAT
import com.zeelauncher.core_designsystem.attr.DesignSystemAttribute

enum class ZeePlayStationSymbol { Cross, Circle, Square, Triangle }

@Composable
fun ZeePlayStationSymbolIcon(
    symbol: ZeePlayStationSymbol,
    color: Color,
    modifier: Modifier = Modifier,
) {
    Canvas(modifier.size(DesignSystemAttribute.ButtonSymbol.Size)) {
        val stroke = DesignSystemAttribute.ButtonSymbol.Stroke.toPx()
        val inset = stroke / TWO_FLOAT
        val style = Stroke(width = stroke, cap = StrokeCap.Square, join = StrokeJoin.Miter)
        when (symbol) {
            ZeePlayStationSymbol.Cross -> {
                drawLine(color, Offset(inset, inset), Offset(size.width - inset, size.height - inset), stroke, StrokeCap.Square)
                drawLine(color, Offset(size.width - inset, inset), Offset(inset, size.height - inset), stroke, StrokeCap.Square)
            }
            ZeePlayStationSymbol.Circle -> drawCircle(
                color = color,
                radius = size.minDimension / TWO_FLOAT - inset,
                style = style,
            )
            ZeePlayStationSymbol.Square -> drawRect(
                color = color,
                topLeft = Offset(inset, inset),
                size = Size(size.width - stroke, size.height - stroke),
                style = style,
            )
            ZeePlayStationSymbol.Triangle -> drawPath(
                path = Path().apply {
                    moveTo(size.width / TWO_FLOAT, stroke)
                    lineTo(size.width - inset, size.height - inset)
                    lineTo(inset, size.height - inset)
                    close()
                },
                color = color,
                style = style,
            )
        }
    }
}
