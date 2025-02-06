package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.*
import de.hsos.prog3.filamentmanagement.data.local.entity.ManufacturerEntity

@Dao
interface ManufacturerDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(manufacturer: ManufacturerEntity)

    @Query("SELECT * FROM manufacturers WHERE id = :id")
    suspend fun getById(id: Int): ManufacturerEntity?

    @Query("SELECT * FROM manufacturers")
    suspend fun getAll(): List<ManufacturerEntity>
}