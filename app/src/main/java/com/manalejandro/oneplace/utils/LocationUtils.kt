package com.manalejandro.oneplace.utils

import android.annotation.SuppressLint
import android.content.Context
import android.location.Geocoder
import android.os.Build
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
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
        val fusedClient = LocationServices.getFusedLocationProviderClient(context)
        val cts = CancellationTokenSource()

        val location = suspendCancellableCoroutine { cont ->
            fusedClient.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cts.token)
                .addOnSuccessListener { loc ->
                    if (loc != null) cont.resume(loc)
                    else cont.resumeWithException(Exception("Location is null. Make sure GPS is enabled."))
                }
                .addOnFailureListener { cont.resumeWithException(it) }
            cont.invokeOnCancellation { cts.cancel() }
        }

        val address = resolveAddress(context, location.latitude, location.longitude)
        return LocationData(location.latitude, location.longitude, address)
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

