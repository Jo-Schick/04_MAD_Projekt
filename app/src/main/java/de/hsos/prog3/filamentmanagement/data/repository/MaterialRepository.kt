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

    fun getMaterial(id: Int): LiveData<Material> {
        return materialDao.getMaterial(id).asLiveData()
    }

    fun getMaterialByType(type: String): LiveData<Material> {
        return materialDao.getMaterialByType(type).asLiveData()
    }
}