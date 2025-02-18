package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer

@Dao
interface ManufacturerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertManufacturer(manufacturer: Manufacturer)

    @Query("SELECT * FROM manufacturer_table ORDER BY name ASC")
    fun getAllManufacturers(): LiveData<List<Manufacturer>>

    @Query("SELECT * FROM manufacturer_table WHERE id = :id")
    fun getManufacturerById(id: Int): LiveData<Manufacturer>
}