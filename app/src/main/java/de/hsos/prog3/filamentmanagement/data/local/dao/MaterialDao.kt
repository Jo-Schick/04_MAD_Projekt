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
    fun getMaterialById(id: Int): Flow<Material>

    @Query("SELECT * FROM material_table WHERE type = :type LIMIT 1")
    fun getMaterialByType(type: String): Flow<Material>

    @Query("UPDATE material_table SET type = :type WHERE id = :id")
    suspend fun updateType(id: Int, type: String)

    @Query("UPDATE material_table SET density = :density WHERE id = :id")
    suspend fun updateDensity(id: Int, density: Double)

    @Query("UPDATE material_table SET extrusionTemp = :extrusionTemp WHERE id = :id")
    suspend fun updateExtrusionTemp(id: Int, extrusionTemp: Int)

    @Query("UPDATE material_table SET bedTemp = :bedTemp WHERE id = :id")
    suspend fun updateBedTemp(id: Int, bedTemp: Int)

}