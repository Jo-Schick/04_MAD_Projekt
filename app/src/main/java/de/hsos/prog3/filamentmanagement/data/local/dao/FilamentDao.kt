package de.hsos.prog3.filamentmanagement.data.local.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament

@Dao
interface FilamentDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFilament(filament: Filament)

    @Query("SELECT * FROM filament_table ORDER BY manufacturerId ASC")
    fun getAllFilaments(): LiveData<List<Filament>>

    @Query("SELECT * FROM filament_table WHERE id = :id")
    fun getFilamentById(id: Int): LiveData<Filament>

    @Query("UPDATE filament_table SET orderLink = :link WHERE id = :id")
    fun updateOrderLink(id: Int, link: String)
}
