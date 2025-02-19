package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import kotlinx.coroutines.flow.Flow
import java.util.UUID

@Dao
interface RollDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    fun insertRoll(roll: Roll): Long

    @Query("UPDATE roll_table SET weightRemaining = :newWeightRemaining WHERE id = :rollId")
    suspend fun updateWeightRemaining(rollId: Int, newWeightRemaining: Double)

    @Query("SELECT * FROM roll_table ORDER BY name ASC")
    fun getAllRolls(): Flow<List<Roll>>

    @Query("SELECT * FROM roll_table WHERE name = :name LIMIT 1")
    fun getRollByName(name: String): Flow<Roll>

    @Query("SELECT * FROM roll_table WHERE id = :id LIMIT 1")
    fun getRollById(id: Int): Flow<Roll>
}