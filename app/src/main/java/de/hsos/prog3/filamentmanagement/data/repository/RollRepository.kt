package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.RollDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll

class RollRepository(private val rollDao: RollDao) {
    val allRolls: LiveData<List<Roll>> = rollDao.getAllRolls().asLiveData()

    fun addRoll(roll: Roll) {
        rollDao.insertRoll(roll)
    }

    suspend fun updateWeightRemaining(rollId: Int, newWeightRemaining: Double) {
        rollDao.updateWeightRemaining(rollId, newWeightRemaining)
    }

    fun getRollByName(name: String): LiveData<Roll> {
        return rollDao.getRollByName(name).asLiveData()
    }

    fun getRollById(id: Int): LiveData<Roll> {
        return rollDao.getRollById(id).asLiveData()
    }
}