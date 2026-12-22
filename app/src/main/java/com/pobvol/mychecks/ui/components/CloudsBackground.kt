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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.pobvol.mychecks.ui.theme.LocalAppAppearance
import kotlin.math.max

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

/**
 * Pure Compose GPU-rendered sky & soft cloud gradient background.
 * Uses 0 MB of bitmap RAM, renders on the very first frame without I/O decoding,
 * scales seamlessly to any aspect ratio/DPI, and adapts to Light and Dark themes.
 */
@Composable
fun CloudsBackground(modifier: Modifier = Modifier) {
    val isDark = LocalAppAppearance.current.isDark

    Box(
        modifier = modifier
            .fillMaxSize()
            .drawWithCache {
                val skyBrush = Brush.verticalGradient(
                    colorStops = if (isDark) DarkSkyColorStops else LightSkyColorStops,
                )
                val maxDim = max(size.width, size.height).coerceAtLeast(1f)
                val cloudGlows = if (isDark) {
                    listOf(
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF6B8EC4).copy(alpha = 0.14f),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.76f, size.height * 0.64f),
                            radius = maxDim * 0.55f,
                        ),
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFF5378B2).copy(alpha = 0.12f),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.22f, size.height * 0.82f),
                            radius = maxDim * 0.60f,
                        ),
                    )
                } else {
                    listOf(
                        Brush.radialGradient(
                            colors = listOf(Color.White.copy(alpha = 0.36f), Color.Transparent),
                            center = Offset(size.width * 0.76f, size.height * 0.62f),
                            radius = maxDim * 0.55f,
                        ),
                        Brush.radialGradient(
                            colors = listOf(Color.White.copy(alpha = 0.32f), Color.Transparent),
                            center = Offset(size.width * 0.20f, size.height * 0.78f),
                            radius = maxDim * 0.65f,
                        ),
                        Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFEAF0F7).copy(alpha = 0.28f),
                                Color.Transparent
                            ),
                            center = Offset(size.width * 0.50f, size.height * 0.96f),
                            radius = maxDim * 0.75f,
                        ),
                    )
                }

                onDrawBehind {
                    drawRect(brush = skyBrush)
                    cloudGlows.forEach { glow ->
                        drawRect(brush = glow)
                    }
                }
            },
    )
}
