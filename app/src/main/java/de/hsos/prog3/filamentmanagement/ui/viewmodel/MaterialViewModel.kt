package de.hsos.prog3.filamentmanagement.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.data.repository.MaterialRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MaterialViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: MaterialRepository

    val allMaterials: LiveData<List<Material>>

    init {
        val materialDao = AppDatabase.getDatabase(application).materialDao()
        repository = MaterialRepository(materialDao)
        allMaterials = repository.allMaterials
    }

    fun addMaterial(material: Material) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addMaterial(material)
        }
    }

    fun getMaterialById(id: Int): LiveData<Material> {
        return repository.getMaterialById(id)
    }

    fun updateType(id: Int, type: String) {
        viewModelScope.launch {
            repository.updateType(id, type)
        }
    }

    fun updateDensity(id: Int, density: Double) {
        viewModelScope.launch {
            repository.updateDensity(id, density)
        }
    }

    fun updateExtrusionTemp(id: Int, extrusionTemp: Int) {
        viewModelScope.launch {
            repository.updateExtrusionTemp(id, extrusionTemp)
        }
    }

    fun updateBedTemp(id: Int, bedTemp: Int) {
        viewModelScope.launch {
            repository.updateBedTemp(id, bedTemp)
        }
    }

}