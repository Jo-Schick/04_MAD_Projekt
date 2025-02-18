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

    fun updateWeightRemaining(rollId: Int, newWeightRemaining: Double) {
        viewModelScope.launch {
            repository.updateWeightRemaining(rollId, newWeightRemaining)
        }
    }

    fun getRollByFilamentId(id: Int): LiveData<Roll> {
        return repository.getRollByFilamentId(id)
    }
}