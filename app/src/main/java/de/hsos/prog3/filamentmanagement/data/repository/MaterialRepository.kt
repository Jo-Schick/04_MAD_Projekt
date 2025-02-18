package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.MaterialDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Material

class MaterialRepository(private val materialDao: MaterialDao) {
    val allMaterials: LiveData<List<Material>> = materialDao.getAllMaterials()

    suspend fun addMaterial(material: Material) {
        materialDao.insertMaterial(material)
    }

    fun getMaterial(id: Int): LiveData<Material> {
        return materialDao.getMaterial(id)
    }

    suspend fun getMaterialByType(type: String): Material? {
        return materialDao.getMaterialByType(type)
    }
}