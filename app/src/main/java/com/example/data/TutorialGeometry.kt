package com.example.data

import com.example.model.GuideStroke
import com.example.model.PointNorm
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

internal object TutorialGeometry {

    fun pt(x: Float, y: Float) = PointNorm(x, y)

    fun line(
        x1: Float,
        y1: Float,
        x2: Float,
        y2: Float,
        colorHex: String = "#181826",
        width: Float = 4.5f,
        construction: Boolean = false
    ): GuideStroke = GuideStroke(
        points = listOf(PointNorm(x1, y1), PointNorm(x2, y2)),
        colorHex = colorHex,
        strokeWidth = width,
        isGuideConstruction = construction
    )

    fun poly(
        vararg coords: Pair<Float, Float>,
        colorHex: String = "#181826",
        width: Float = 4.5f,
        construction: Boolean = false
    ): GuideStroke = GuideStroke(
        points = coords.map { PointNorm(it.first, it.second) },
        colorHex = colorHex,
        strokeWidth = width,
        isGuideConstruction = construction
    )

    fun oval(
        cx: Float,
        cy: Float,
        rx: Float,
        ry: Float,
        startDeg: Float = 0f,
        endDeg: Float = 360f,
        steps: Int = 36,
        colorHex: String = "#181826",
        width: Float = 4.5f,
        construction: Boolean = false
    ): GuideStroke {
        val pts = (0..steps).map { i ->
            val deg = startDeg + (endDeg - startDeg) * (i.toFloat() / steps)
            val rad = deg * (PI / 180.0)
            PointNorm(
                x = (cx + rx * cos(rad).toFloat()).coerceIn(0.02f, 0.98f),
                y = (cy + ry * sin(rad).toFloat()).coerceIn(0.02f, 0.98f)
            )
        }
        return GuideStroke(pts, colorHex, width, construction)
    }

    fun circle(
        cx: Float,
        cy: Float,
        r: Float,
        colorHex: String = "#181826",
        width: Float = 4.5f,
        construction: Boolean = false
    ): GuideStroke = oval(cx, cy, r, r, 0f, 360f, 36, colorHex, width, construction)

    fun quad(
        x0: Float,
        y0: Float,
        cx: Float,
        cy: Float,
        x1: Float,
        y1: Float,
        segments: Int = 18,
        colorHex: String = "#181826",
        width: Float = 4.5f,
        construction: Boolean = false
    ): GuideStroke {
        val pts = (0..segments).map { i ->
            val t = i.toFloat() / segments
            val inv = 1f - t
            val x = inv * inv * x0 + 2f * inv * t * cx + t * t * x1
            val y = inv * inv * y0 + 2f * inv * t * cy + t * t * y1
            PointNorm(x.coerceIn(0.02f, 0.98f), y.coerceIn(0.02f, 0.98f))
        }
        return GuideStroke(pts, colorHex, width, construction)
    }

    fun cubic(
        x0: Float,
        y0: Float,
        c1x: Float,
        c1y: Float,
        c2x: Float,
        c2y: Float,
        x1: Float,
        y1: Float,
        segments: Int = 22,
        colorHex: String = "#181826",
        width: Float = 4.5f,
        construction: Boolean = false
    ): GuideStroke {
        val pts = (0..segments).map { i ->
            val t = i.toFloat() / segments
            val inv = 1f - t
            val x = inv * inv * inv * x0 + 3f * inv * inv * t * c1x + 3f * inv * t * t * c2x + t * t * t * x1
            val y = inv * inv * inv * y0 + 3f * inv * inv * t * c1y + 3f * inv * t * t * c2y + t * t * t * y1
            PointNorm(x.coerceIn(0.02f, 0.98f), y.coerceIn(0.02f, 0.98f))
        }
        return GuideStroke(pts, colorHex, width, construction)
    }
}
