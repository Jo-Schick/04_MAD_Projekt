package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.FilamentEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FilamentDao {

    @Query("SELECT * FROM filaments")
    fun getAllFilaments(): Flow<List<FilamentEntity>>

    @Query("SELECT * FROM filaments")
    suspend fun getAllFilamentsOnce(): List<FilamentEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(filaments: List<FilamentEntity>)
}
