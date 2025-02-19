package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.ManufacturerDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import kotlinx.coroutines.flow.Flow

class ManufacturerRepository(private val manufacturerDao: ManufacturerDao) {
    val allManufacturers: LiveData<List<Manufacturer>> = manufacturerDao.getAllManufacturers().asLiveData()

    suspend fun addManufacturer(manufacturer: Manufacturer) {
        manufacturerDao.insertManufacturer(manufacturer)
    }

    fun getManufacturerById(int: Int): LiveData<Manufacturer> {
        return manufacturerDao.getManufacturerById(int).asLiveData()
    }

    fun getManufacturerByName(name: String): LiveData<Manufacturer> {
        return manufacturerDao.getManufacturerByName(name).asLiveData()
    }

    suspend fun updateName(id: Int, name: String) {
        manufacturerDao.updateName(id, name)
    }
}