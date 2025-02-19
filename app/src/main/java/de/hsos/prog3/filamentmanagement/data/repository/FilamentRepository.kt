package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.FilamentDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament

class FilamentRepository(private val filamentDao: FilamentDao) {
    val allFilaments: LiveData<List<Filament>> = filamentDao.getAllFilaments()

    suspend fun addFilament(filament: Filament) {
        filamentDao.insertFilament(filament)
    }

    fun getFilamentById(int: Int): LiveData<Filament> {
        return filamentDao.getFilamentById(int)
    }

    suspend fun updateOrderLink(id: Int, link: String) {
        filamentDao.updateOrderLink(id, link)
    }
}
