package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import java.util.UUID

@Dao
interface RollDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoll(roll: Roll)

    @Query("SELECT * FROM roll_table ORDER BY id ASC")
    fun getAllRolls(): LiveData<List<Roll>>
}