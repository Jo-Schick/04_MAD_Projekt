package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.MaterialDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import kotlinx.coroutines.flow.Flow

class MaterialRepository(private val materialDao: MaterialDao) {
    val allMaterials: LiveData<List<Material>> = materialDao.getAllMaterials().asLiveData()

    suspend fun addMaterial(material: Material) {
        materialDao.insertMaterial(material)
    }

    fun getMaterialById(id: Int): LiveData<Material> {
        return materialDao.getMaterialById(id).asLiveData()
    }

    fun getMaterialByType(type: String): LiveData<Material> {
        return materialDao.getMaterialByType(type).asLiveData()
    }

    suspend fun updateType(id: Int, type: String) {
        materialDao.updateType(id, type)
    }

    suspend fun updateDensity(id: Int, density: Double) {
        materialDao.updateDensity(id, density)
    }

    suspend fun updateExtrusionTemp(id: Int, extrusionTemp: Int) {
        materialDao.updateExtrusionTemp(id, extrusionTemp)
    }

    suspend fun updateBedTemp(id: Int, bedTemp: Int) {
        materialDao.updateBedTemp(id, bedTemp)
    }
}