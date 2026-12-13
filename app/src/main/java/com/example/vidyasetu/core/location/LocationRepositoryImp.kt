
package com.example.vidyasetu.core.location

import javax.inject.Inject

class LocationRepositoryImp @Inject constructor(
    private val locationManager: LocationManager
) : LocationRepository {

    override suspend fun getCurrentLocation(): LocationResult {
        return locationManager.getCurrentLocation()
    }

    override fun hasLocationPermission(): Boolean {
        return locationManager.hasLocationPermission()
    }
}
