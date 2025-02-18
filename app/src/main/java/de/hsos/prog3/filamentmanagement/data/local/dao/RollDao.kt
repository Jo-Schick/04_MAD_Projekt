package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll

@Dao
interface RollDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoll(roll: Roll)

    @Query("SELECT * FROM roll_table ORDER BY id ASC")
    fun getAllRolls(): LiveData<List<Roll>>

    @Query("UPDATE roll_table SET weightRemaining = :newWeightRemaining WHERE id = :rollId")
    suspend fun updateWeightRemaining(rollId: Int, newWeightRemaining: Double)

    @Query("SELECT * FROM roll_table WHERE filamentId = :filamentId")
    fun getRollByFilamentId(filamentId: Int): LiveData<Roll>
}