package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.ManufacturerDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer

class ManufacturerRepository(private val manufacturerDao: ManufacturerDao) {
    val allManufacturers: LiveData<List<Manufacturer>> = manufacturerDao.getAllManufacturers()

    suspend fun addManufacturer(manufacturer: Manufacturer) {
        manufacturerDao.insertManufacturer(manufacturer)
    }

    fun getManufacturerById(int: Int): LiveData<Manufacturer> {
        return manufacturerDao.getManufacturerById(int)
    }

}