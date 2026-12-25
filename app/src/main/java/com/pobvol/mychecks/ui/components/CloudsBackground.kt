/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Canvas
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.ImageBitmapConfig
import androidx.compose.ui.graphics.drawscope.CanvasDrawScope
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import kotlin.math.max
import kotlin.math.roundToInt

private val LightSkyColorStops = arrayOf(
    0.00f to Color(0xFF2B4478),
    0.34f to Color(0xFF4267A4),
    0.62f to Color(0xFF8AAAD4),
    0.84f to Color(0xFFD5E1EE),
    1.00f to Color(0xFFBDC8D6),
)

private val DarkSkyColorStops = arrayOf(
    0.00f to Color(0xFF0A1224),
    0.38f to Color(0xFF132342),
    0.72f to Color(0xFF1E355E),
    1.00f to Color(0xFF294470),
)

private const val MAX_CACHED_BACKGROUND_EDGE_PX = 720f

/**
 * Pure Compose sky & soft cloud gradient background.
 * Pre-renders the multi-pass sky and radial glow gradients once per size/theme into a compact
 * cached ImageBitmap so every subsequent frame only draws a single texture blit (no multi-pass
 * full-screen fragment shader overdraw on Desktop/SwiftShader or low-end GPUs).
 */
@Composable
fun CloudsBackground(modifier: Modifier = Modifier) {
    val isDark = LocalAppAppearance.current.isDark

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawWithCache {
                val widthPx = size.width.roundToInt()
                val heightPx = size.height.roundToInt()
                if (widthPx <= 0 || heightPx <= 0) {
                    return@drawWithCache onDrawBehind {}
                }

                val maxEdge = max(widthPx, heightPx).toFloat()
                val scale = (MAX_CACHED_BACKGROUND_EDGE_PX / maxEdge).coerceAtMost(1f)
                val bmpWidth = (widthPx * scale).roundToInt().coerceAtLeast(1)
                val bmpHeight = (heightPx * scale).roundToInt().coerceAtLeast(1)
                val bmpSize = Size(bmpWidth.toFloat(), bmpHeight.toFloat())
                val maxDim = max(bmpSize.width, bmpSize.height).coerceAtLeast(1f)

                val skyBrush = Brush.verticalGradient(
                    colorStops = if (isDark) DarkSkyColorStops else LightSkyColorStops,
                    startY = 0f,
                    endY = bmpSize.height,
                )
                val cloudGlows = if (isDark) {
                    listOf(
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF6B8EC4).copy(alpha = 0.14f),
                                Color.Transparent
                            ),
                            center = Offset(bmpSize.width * 0.76f, bmpSize.height * 0.64f),
                            radius = maxDim * 0.55f,
                        ),
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF5378B2).copy(alpha = 0.12f),
                                Color.Transparent
                            ),
                            center = Offset(bmpSize.width * 0.22f, bmpSize.height * 0.82f),
                            radius = maxDim * 0.60f,
                        ),
                    )
                } else {
                    listOf(
                        Brush.radialGradient(
                            colors = listOf(Color.White.copy(alpha = 0.36f), Color.Transparent),
                            center = Offset(bmpSize.width * 0.76f, bmpSize.height * 0.62f),
                            radius = maxDim * 0.55f,
                        ),
                        Brush.radialGradient(
                            colors = listOf(Color.White.copy(alpha = 0.32f), Color.Transparent),
                            center = Offset(bmpSize.width * 0.20f, bmpSize.height * 0.78f),
                            radius = maxDim * 0.65f,
                        ),
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFEAF0F7).copy(alpha = 0.28f),
                                Color.Transparent
                            ),
                            center = Offset(bmpSize.width * 0.50f, bmpSize.height * 0.96f),
                            radius = maxDim * 0.75f,
                        ),
                    )
                }

                val cachedBitmap = ImageBitmap(
                    width = bmpWidth,
                    height = bmpHeight,
                    config = ImageBitmapConfig.Argb8888,
                )
                CanvasDrawScope().draw(
                    density = this,
                    layoutDirection = layoutDirection,
                    canvas = Canvas(cachedBitmap),
                    size = bmpSize,
                ) {
                    drawRect(brush = skyBrush)
                    cloudGlows.forEach { glow ->
                        drawRect(brush = glow)
                    }
                }

                val dstSize = IntSize(widthPx, heightPx)
                onDrawBehind {
                    drawImage(
                        image = cachedBitmap,
                        dstOffset = IntOffset.Zero,
                        dstSize = dstSize,
                        filterQuality = FilterQuality.Medium,
                    )
                }
            },
    )
}
