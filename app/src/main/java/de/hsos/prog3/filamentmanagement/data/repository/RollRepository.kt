package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.asLiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.RollDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll

class RollRepository(private val rollDao: RollDao) {
    val allRolls: LiveData<List<Roll>> = rollDao.getAllRolls().asLiveData()

    suspend fun addRoll(roll: Roll) {
        rollDao.insertRoll(roll)
    }

    fun getRollByName(name: String): LiveData<Roll> {
        return rollDao.getRollByName(name).asLiveData()
    }

    fun getRollById(id: Int): LiveData<Roll> {
        return rollDao.getRollById(id).asLiveData()
    }

    suspend fun updateName(id: Int, name: String) {
        rollDao.updateName(id, name)
    }

    suspend fun updateEmptyWeight(id: Int, emptyWeight: Int) {
        rollDao.updateEmptyWeight(id, emptyWeight)
    }

    suspend fun updateFullWeight(id: Int, fullWeight: Int) {
        rollDao.updateFullWeight(id, fullWeight)
    }
}