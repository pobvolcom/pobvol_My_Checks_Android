/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.ui.components

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.produceState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.res.painterResource
import com.pobvol.mychecks.R
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Process-wide cache for the downsampled clouds sky background bitmap so it is
 * decoded once off the main thread (~3 MB instead of 12 MB RGBA) and reused
 * across all screens without repeated main-thread decoding or GPU re-uploads.
 */
object CloudsBackgroundCache {
    @Volatile
    private var cached: ImageBitmap? = null

    fun getOrNull(): ImageBitmap? = cached

    fun loadSync(context: Context): ImageBitmap? {
        cached?.let { return it }
        synchronized(this) {
            cached?.let { return it }
            val opts = BitmapFactory.Options().apply {
                inSampleSize = 2
                inPreferredConfig = Bitmap.Config.ARGB_8888
            }
            val bitmap = BitmapFactory.decodeResource(context.resources, R.drawable.clouds, opts)
            val imageBitmap = bitmap?.asImageBitmap()
            if (imageBitmap != null) {
                cached = imageBitmap
            }
            return imageBitmap
        }
    }
}

private val CloudsFallbackColor = Color(0xFF28466E)

@Composable
fun CloudsBackground(modifier: Modifier = Modifier) {
    if (LocalInspectionMode.current) {
        Image(
            painter = painterResource(id = R.drawable.clouds),
            contentDescription = null,
            contentScale = ContentScale.Crop,
            modifier = modifier.fillMaxSize(),
        )
        return
    }

    val context = LocalContext.current.applicationContext
    val cachedBitmap by produceState(initialValue = CloudsBackgroundCache.getOrNull()) {
        if (value == null) {
            value = withContext(Dispatchers.IO) {
                CloudsBackgroundCache.loadSync(context)
            }
        }
    }

    val bitmap = cachedBitmap
    if (bitmap != null) {
        Image(
            bitmap = bitmap,
            contentDescription = null,
            contentScale = ContentScale.Crop,
            filterQuality = FilterQuality.Low,
            modifier = modifier.fillMaxSize(),
        )
    } else {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(CloudsFallbackColor),
        )
    }
}
