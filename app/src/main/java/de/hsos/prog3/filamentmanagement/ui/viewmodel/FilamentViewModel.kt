package de.hsos.prog3.filamentmanagement.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.repository.FilamentRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class FilamentViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: FilamentRepository

    val allFilaments: LiveData<List<Filament>>

    init {
        val filamentDao = AppDatabase.getDatabase(application).filamentDao()
        repository = FilamentRepository(filamentDao)
        allFilaments = repository.allFilaments
    }

    fun addFilament(filament: Filament) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addFilament(filament)
        }
    }

    fun getFilamentById(id: Int): LiveData<Filament> {
        return repository.getFilamentById(id)
    }

    fun updateOrderLink(id: Int, link: String) {
        viewModelScope.launch {
            repository.updateOrderLink(id, link)
        }
    }

    fun updateRemainingWeight(id: Int, newRemainingWeight: Int) {
        viewModelScope.launch {
            repository.updateRemainingWeight(id, newRemainingWeight)
        }
    }

    fun deleteFilamentById(id: Int) {
        viewModelScope.launch {
            repository.deleteFilamentById(id)
        }
    }
}