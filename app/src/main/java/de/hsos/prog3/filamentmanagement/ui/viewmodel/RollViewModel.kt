package de.hsos.prog3.filamentmanagement.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import de.hsos.prog3.filamentmanagement.data.repository.RollRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class RollViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: RollRepository

    val allRolls: LiveData<List<Roll>>

    init {
        val rollDao = AppDatabase.getDatabase(application).rollDao()
        repository = RollRepository(rollDao)
        allRolls = repository.allRolls
    }

    fun addRoll(roll: Roll) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.addRoll(roll)
        }
    }

    fun getRollById(id: Int): LiveData<Roll> {
        return repository.getRollById(id)
    }

    fun updateName(id: Int, name: String) {
        viewModelScope.launch {
            repository.updateName(id, name)
        }
    }

    fun updateEmptyWeight(id: Int, emptyWeight: Int) {
        viewModelScope.launch {
            repository.updateEmptyWeight(id, emptyWeight)
        }
    }

    fun updateFullWeight(id: Int, fullWeight: Int) {
        viewModelScope.launch {
            repository.updateFullWeight(id, fullWeight)
        }
    }
}