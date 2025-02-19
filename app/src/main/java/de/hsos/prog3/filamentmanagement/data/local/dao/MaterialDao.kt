package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import kotlinx.coroutines.flow.Flow

@Dao
interface MaterialDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMaterial(material: Material): Long

    @Query("SELECT * FROM material_table ORDER BY type ASC")
    fun getAllMaterials(): Flow<List<Material>>

    @Query("SELECT * FROM material_table WHERE id = :id")
    fun getMaterial(id: Int): Flow<Material>

    @Query("SELECT * FROM material_table WHERE type = :type LIMIT 1")
    fun getMaterialByType(type: String): Flow<Material>

}