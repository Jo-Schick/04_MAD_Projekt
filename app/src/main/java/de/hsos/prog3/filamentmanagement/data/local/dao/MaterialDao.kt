package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.*
import de.hsos.prog3.filamentmanagement.data.local.entity.MaterialEntity
import java.util.UUID

@Dao
interface MaterialDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(material: MaterialEntity)

    @Query("SELECT * FROM materials WHERE id = :id")
    suspend fun getById(id: Int): MaterialEntity?

    @Query("SELECT * FROM materials")
    suspend fun getAll(): List<MaterialEntity>
}