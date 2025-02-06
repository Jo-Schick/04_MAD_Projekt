package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.*
import de.hsos.prog3.filamentmanagement.data.local.entity.RollEntity
import java.util.UUID

@Dao
interface RollDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(roll: RollEntity)

    @Query("SELECT * FROM rolls WHERE id = :id")
    suspend fun getById(id: UUID): RollEntity?

    @Query("SELECT * FROM rolls")
    suspend fun getAll(): List<RollEntity>
}