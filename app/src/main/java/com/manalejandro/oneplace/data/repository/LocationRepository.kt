package com.manalejandro.oneplace.data.repository

import android.content.Context
import com.manalejandro.oneplace.data.local.database.AppDatabase
import com.manalejandro.oneplace.data.local.entity.SavedLocation
import com.manalejandro.oneplace.utils.LocationUtils
import kotlinx.coroutines.flow.Flow

class LocationRepository(context: Context) {

    private val dao = AppDatabase.getDatabase(context).savedLocationDao()

    fun getAllLocations(): Flow<List<SavedLocation>> = dao.getAllLocations()

    suspend fun getById(id: Long): SavedLocation? = dao.getById(id)

    suspend fun saveCurrentLocation(context: Context, label: String): Result<SavedLocation> =
        runCatching {
            val data = LocationUtils.getCurrentLocationWithAddress(context)
            val location = SavedLocation(
                latitude = data.latitude,
                longitude = data.longitude,
                address = data.address,
                label = label.ifBlank { data.address.take(30) }
            )
            dao.insert(location)
            location
        }

    suspend fun deleteLocation(id: Long) = dao.deleteById(id)
}

