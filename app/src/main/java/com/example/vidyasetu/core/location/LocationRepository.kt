
package com.example.vidyasetu.core.location

interface LocationRepository {

    suspend fun getCurrentLocation(): LocationResult

    fun hasLocationPermission(): Boolean
}
