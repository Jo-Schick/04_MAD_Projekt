package de.hsos.prog3.filamentmanagement.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.repository.ManufacturerRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class ManufacturerViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: ManufacturerRepository

    val allManufacturers: LiveData<List<Manufacturer>>

    init {
        val manufacturerDao = AppDatabase.getDatabase(application).manufacturerDao()
        repository = ManufacturerRepository(manufacturerDao)
        allManufacturers = repository.allManufacturers

    }

    fun addManufacturer(manufacturer: Manufacturer) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addManufacturer(manufacturer)
        }
    }

    fun updateName(id: Int, name: String) {
        viewModelScope.launch {
            repository.updateName(id, name)
        }
    }

    fun getManufacturersById(id: Int): LiveData<Manufacturer> {
        return repository.getManufacturerById(id)
    }
}