package com.manalejandro.oneplace.utils

import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import android.os.CancellationSignal
import android.os.Handler
import android.os.Looper
import java.util.function.Consumer
import kotlinx.coroutines.suspendCancellableCoroutine
import java.util.Locale
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val address: String
)

object LocationUtils {

    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocationWithAddress(context: Context): LocationData {
        val locationManager = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val location = getLocationFromManager(locationManager)

        val address = resolveAddress(context, location.latitude, location.longitude)
        return LocationData(location.latitude, location.longitude, address)
    }

    @SuppressLint("MissingPermission")
    private suspend fun getLocationFromManager(manager: LocationManager): Location {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            return suspendCancellableCoroutine { cont ->
                val callback = Consumer<Location?> { location ->
                    if (location != null) cont.resume(location)
                    else cont.resumeWithException(
                        Exception("Location is null. Make sure GPS is enabled.")
                    )
                }
                val provider = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S)
                    LocationManager.FUSED_PROVIDER
                else
                    LocationManager.GPS_PROVIDER
                try {
                    manager.getCurrentLocation(
                        provider,
                        null,
                        Handler(Looper.getMainLooper())::post,
                        callback
                    )
                } catch (e: SecurityException) {
                    cont.resumeWithException(e)
                } catch (e: IllegalArgumentException) {
                    cont.resumeWithException(e)
                }
            }
        }

        return suspendCancellableCoroutine { cont ->
            val provider = when {
                manager.isProviderEnabled(LocationManager.GPS_PROVIDER) -> LocationManager.GPS_PROVIDER
                manager.isProviderEnabled(LocationManager.NETWORK_PROVIDER) -> LocationManager.NETWORK_PROVIDER
                else -> {
                    cont.resumeWithException(Exception("No location provider available"))
                    return@suspendCancellableCoroutine
                }
            }
            val listener = object : android.location.LocationListener {
                override fun onLocationChanged(location: Location) {
                    manager.removeUpdates(this)
                    cont.resume(location)
                }
                @Suppress("DEPRECATION")
                override fun onStatusChanged(provider: String?, status: Int, extras: android.os.Bundle?) {}
                override fun onProviderEnabled(provider: String) {}
                override fun onProviderDisabled(provider: String) {}
            }
            @Suppress("DEPRECATION")
            manager.requestSingleUpdate(provider, listener, Looper.getMainLooper())
            cont.invokeOnCancellation {
                manager.removeUpdates(listener)
            }
        }
    }

    private suspend fun resolveAddress(context: Context, lat: Double, lon: Double): String {
        return try {
            val geocoder = Geocoder(context, Locale.getDefault())
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                suspendCancellableCoroutine { cont ->
                    geocoder.getFromLocation(lat, lon, 1) { addresses ->
                        cont.resume(addresses.firstOrNull()?.getAddressLine(0) ?: "%.6f, %.6f".format(lat, lon))
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                val addresses = geocoder.getFromLocation(lat, lon, 1)
                addresses?.firstOrNull()?.getAddressLine(0) ?: "%.6f, %.6f".format(lat, lon)
            }
        } catch (e: Exception) {
            "%.6f, %.6f".format(lat, lon)
        }
    }
}

