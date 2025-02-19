package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import kotlinx.coroutines.flow.Flow

@Dao
interface ManufacturerDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertManufacturer(manufacturer: Manufacturer): Long

    @Query("SELECT * FROM manufacturer_table ORDER BY name ASC")
    fun getAllManufacturers(): Flow<List<Manufacturer>>

    @Query("SELECT * FROM manufacturer_table WHERE id = :id")
    fun getManufacturerById(id: Int): Flow<Manufacturer>

    @Query("SELECT * FROM manufacturer_table WHERE name = :name LIMIT 1")
    fun getManufacturerByName(name: String): Flow<Manufacturer>

    @Query("UPDATE manufacturer_table SET name = :name WHERE id = :id")
    suspend fun updateName(id: Int, name: String)
}