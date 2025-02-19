package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import kotlinx.coroutines.flow.Flow

@Dao
interface RollDao {
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertRoll(roll: Roll): Long

    @Query("SELECT * FROM roll_table ORDER BY name ASC")
    fun getAllRolls(): Flow<List<Roll>>

    @Query("SELECT * FROM roll_table WHERE name = :name LIMIT 1")
    fun getRollByName(name: String): Flow<Roll>

    @Query("SELECT * FROM roll_table WHERE id = :id LIMIT 1")
    fun getRollById(id: Int): Flow<Roll>

    @Query("UPDATE roll_table SET name = :name WHERE id = :id")
    suspend fun updateName(id: Int, name: String)

    @Query("UPDATE roll_table SET emptyWeight = :emptyWeight WHERE id = :id")
    suspend fun updateEmptyWeight(id: Int, emptyWeight: Int)

    @Query("UPDATE roll_table SET fullWeight = :fullWeight WHERE id = :id")
    suspend fun updateFullWeight(id: Int, fullWeight: Int)
}