package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import kotlinx.coroutines.flow.Flow

@Dao
interface FilamentDao {

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertFilament(filament: Filament)

    @Query("SELECT * FROM filament_table ORDER BY manufacturerId ASC")
    fun getAllFilaments(): Flow<List<Filament>>

    @Query("SELECT * FROM filament_table WHERE id = :id")
    fun getFilamentById(id: Int): Flow<Filament>

    @Query("UPDATE filament_table SET orderLink = :link WHERE id = :id")
    suspend fun updateOrderLink(id: Int, link: String)

    @Query("UPDATE filament_table SET weightRemaining = :newWeightRemaining WHERE id = :id")
    suspend fun updateWeightRemaining(id: Int, newWeightRemaining: Int)

    @Query("DELETE FROM filament_table WHERE id = :id")
    suspend fun deleteFilamentById(id: Int)
}
