
package com.example.vidyasetu.core.location

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.content.ContextCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withTimeoutOrNull
import javax.inject.Inject
import javax.inject.Singleton

data class LocationData(
    val latitude: Double,
    val longitude: Double,
    val accuracy: Float? = null
)

sealed interface LocationResult {

    data class Success(
        val location: LocationData
    ) : LocationResult

    data class Error(
        val message: String
    ) : LocationResult

    data object PermissionDenied : LocationResult

    data object LocationUnavailable : LocationResult
}

@Singleton
class LocationManager @Inject constructor(
    @ApplicationContext
    private val context: Context,
    private val fusedLocationClient: FusedLocationProviderClient
) {

    fun hasLocationPermission(): Boolean {
        return hasFineLocationPermission() ||
                hasCoarseLocationPermission()
    }

    private fun hasFineLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    private fun hasCoarseLocationPermission(): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): LocationResult {

        if (!hasLocationPermission()) {
            return LocationResult.PermissionDenied
        }

        val cancellationTokenSource =
            CancellationTokenSource()

        return try {

            val priority = if (hasFineLocationPermission()) {
                Priority.PRIORITY_HIGH_ACCURACY
            } else {
                Priority.PRIORITY_BALANCED_POWER_ACCURACY
            }

            val location = withTimeoutOrNull(15_000L) {
                fusedLocationClient.getCurrentLocation(
                    priority,
                    cancellationTokenSource.token
                ).await()
            }

            if (location != null) {
                LocationResult.Success(
                    LocationData(
                        latitude = location.latitude,
                        longitude = location.longitude,
                        accuracy = if (location.hasAccuracy()) {
                            location.accuracy
                        } else {
                            null
                        }
                    )
                )
            } else {
                LocationResult.LocationUnavailable
            }

        } catch (exception: CancellationException) {

            throw exception

        } catch (exception: SecurityException) {

            LocationResult.PermissionDenied

        } catch (exception: Exception) {

            LocationResult.Error(
                message = "Unable to retrieve current location."
            )

        } finally {

            cancellationTokenSource.cancel()
        }
    }
}
