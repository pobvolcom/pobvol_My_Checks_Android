/*
 *  My software is <a href="https://en.wikipedia.org/wiki/Free_software" target="_blank" rel="nofollow">Free Software</a>☯ and delivered as open source via <a href="https://github.com/pobvolcom/" target="_blank" rel="nofollow">GitHub</a>☯. You can download, install, operate, modify, and redistribute my software under the terms of the <a href="https://www.gnu.org/licenses/gpl-3.0" target="_blank" rel="nofollow">GNU General Public License v3</a>☯. Copyright © 2026 Volker Pobloth, pobvol Software Services, poppi66292@gmail.com. Developed with Google Android Studio and Gemini 3.5 Flash Lite and Gemini 3.6 Flash
 */

package com.pobvol.mychecks.util

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Build
import android.os.CancellationSignal
import android.os.Handler
import android.os.Looper
import android.widget.Toast
import androidx.core.content.ContextCompat
import androidx.core.location.LocationManagerCompat
import androidx.core.net.toUri
import com.pobvol.mychecks.R
import java.util.Locale

enum class LocationError {
    PERMISSION_DENIED,
    LOCATION_DISABLED,
    UNAVAILABLE,
}

object LocationUtil {
    private val COORDINATES_REGEX = Regex("""(-?\d{1,2}(?:\.\d+)?)\s*,\s*(-?\d{1,3}(?:\.\d+)?)""")

    fun hasLocationPermission(context: Context): Boolean {
        val fine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION,
        ) == PackageManager.PERMISSION_GRANTED
        return fine || coarse
    }

    fun formatCoordinates(location: Location): String {
        return String.format(Locale.US, "%.6f, %.6f", location.latitude, location.longitude)
    }

    fun extractCoordinates(text: String?): Pair<Double, Double>? {
        if (text.isNullOrBlank()) return null
        val match = COORDINATES_REGEX.find(text) ?: return null
        val lat = match.groupValues[1].toDoubleOrNull() ?: return null
        val lon = match.groupValues[2].toDoubleOrNull() ?: return null
        if (lat !in -90.0..90.0 || lon !in -180.0..180.0) return null
        return Pair(lat, lon)
    }

    fun openInMaps(context: Context, lat: Double, lon: Double) {
        val latStr = String.format(Locale.US, "%.6f", lat)
        val lonStr = String.format(Locale.US, "%.6f", lon)
        try {
            val uri = "geo:$latStr,$lonStr?q=$latStr,$lonStr".toUri()
            val intent = Intent(Intent.ACTION_VIEW, uri).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (_: Exception) {
            Toast.makeText(
                context,
                context.getString(R.string.msg_cannot_open_map),
                Toast.LENGTH_SHORT,
            ).show()
        }
    }

    /**
     * Requests a single current location fix using only Android's native [LocationManager]
     * (no Google Play Services). Returns a cancel callback that must be invoked if the caller
     * leaves the screen or cancels the request.
     */
    @SuppressLint("MissingPermission")
    fun requestCurrentLocation(
        context: Context,
        timeoutMs: Long = 12_000L,
        onSuccess: (Location) -> Unit,
        onError: (LocationError) -> Unit,
    ): () -> Unit {
        val appContext = context.applicationContext
        if (!hasLocationPermission(appContext)) {
            onError(LocationError.PERMISSION_DENIED)
            return {}
        }

        val lm = appContext.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
        if (lm == null || !LocationManagerCompat.isLocationEnabled(lm)) {
            onError(LocationError.LOCATION_DISABLED)
            return {}
        }

        val gpsEnabled = runCatching { lm.isProviderEnabled(LocationManager.GPS_PROVIDER) }
            .getOrDefault(false)
        val networkEnabled = runCatching { lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER) }
            .getOrDefault(false)

        if (!gpsEnabled && !networkEnabled) {
            val fallback = getBestLastKnownLocation(lm)
            if (fallback != null) {
                onSuccess(fallback)
            } else {
                onError(LocationError.LOCATION_DISABLED)
            }
            return {}
        }

        val mainHandler = Handler(Looper.getMainLooper())
        val cancellationSignals = mutableListOf<CancellationSignal>()
        val activeListeners = mutableListOf<LocationListener>()
        var finished = false
        var bestNetworkLocation: Location? = null
        var networkFallbackRunnable: Runnable? = null
        var timeoutRunnable: Runnable? = null

        fun cleanup() {
            timeoutRunnable?.let { mainHandler.removeCallbacks(it) }
            networkFallbackRunnable?.let { mainHandler.removeCallbacks(it) }
            cancellationSignals.forEach { signal ->
                try {
                    signal.cancel()
                } catch (_: Exception) {
                }
            }
            cancellationSignals.clear()
            activeListeners.forEach { listener ->
                try {
                    lm.removeUpdates(listener)
                } catch (_: Exception) {
                }
            }
            activeListeners.clear()
        }

        fun completeWithLocation(location: Location) {
            if (finished) return
            finished = true
            cleanup()
            onSuccess(location)
        }

        fun completeWithError(error: LocationError) {
            if (finished) return
            finished = true
            cleanup()
            onError(error)
        }

        fun handleProviderLocation(provider: String, location: Location?) {
            if (finished || location == null) return
            if (provider == LocationManager.GPS_PROVIDER || !gpsEnabled) {
                completeWithLocation(location)
            } else {
                // Keep network fix and give GPS a short window to provide a more accurate fix
                bestNetworkLocation = location
                if (networkFallbackRunnable == null) {
                    val runnable = Runnable {
                        if (!finished) {
                            completeWithLocation(bestNetworkLocation)
                        }
                    }
                    networkFallbackRunnable = runnable
                    mainHandler.postDelayed(runnable, 2_500L)
                }
            }
        }

        val providers = buildList {
            if (gpsEnabled) add(LocationManager.GPS_PROVIDER)
            if (networkEnabled) add(LocationManager.NETWORK_PROVIDER)
        }

        val timeoutTask = Runnable {
            if (finished) return@Runnable
            val fallback = bestNetworkLocation ?: getBestLastKnownLocation(lm)
            if (fallback != null) {
                completeWithLocation(fallback)
            } else {
                completeWithError(LocationError.UNAVAILABLE)
            }
        }
        timeoutRunnable = timeoutTask
        mainHandler.postDelayed(timeoutTask, timeoutMs)

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val mainExecutor = ContextCompat.getMainExecutor(appContext)
            providers.forEach { provider ->
                val signal = CancellationSignal()
                cancellationSignals.add(signal)
                try {
                    lm.getCurrentLocation(provider, signal, mainExecutor) { location ->
                        handleProviderLocation(provider, location)
                    }
                } catch (_: Exception) {
                }
            }
        } else {
            providers.forEach { provider ->
                val listener = LocationListener { location ->
                    handleProviderLocation(provider, location)
                }
                activeListeners.add(listener)
                try {
                    lm.requestLocationUpdates(
                        provider,
                        500L,
                        0f,
                        listener,
                        Looper.getMainLooper(),
                    )
                } catch (_: Exception) {
                }
            }
        }

        return {
            if (!finished) {
                finished = true
                cleanup()
            }
        }
    }

    @SuppressLint("MissingPermission")
    private fun getBestLastKnownLocation(lm: LocationManager): Location? {
        val candidateProviders = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER,
        )
        var best: Location? = null
        for (provider in candidateProviders) {
            val loc = runCatching { lm.getLastKnownLocation(provider) }.getOrNull() ?: continue
            if (best == null || loc.time > best.time) {
                best = loc
            }
        }
        return best
    }
}
