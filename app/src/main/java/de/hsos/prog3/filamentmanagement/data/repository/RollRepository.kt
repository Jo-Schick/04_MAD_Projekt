package de.hsos.prog3.filamentmanagement.data.repository

import androidx.lifecycle.LiveData
import de.hsos.prog3.filamentmanagement.data.local.dao.RollDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll

class RollRepository(private val rollDao: RollDao) {
    val allRolls: LiveData<List<Roll>> = rollDao.getAllRolls()

    suspend fun addRoll(roll: Roll) {
        rollDao.insertRoll(roll)
    }
}