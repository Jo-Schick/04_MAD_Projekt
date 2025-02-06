package de.hsos.prog3.filamentmanagement.data.repository

import de.hsos.prog3.filamentmanagement.data.local.dao.FilamentDao
import de.hsos.prog3.filamentmanagement.data.local.entity.FilamentEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class FilamentRepository(private val filamentDao: FilamentDao) {

    fun getAllFilaments(): Flow<List<FilamentEntity>> {
        return filamentDao.getAllFilaments()
    }

    suspend fun getAllFilamentsOnce(): List<FilamentEntity> {
        return filamentDao.getAllFilamentsOnce()
    }

    suspend fun insertDummyData() {
        // Prüfen, ob bereits Daten vorhanden sind, um doppelte Einträge zu vermeiden
        if (getAllFilamentsOnce().isEmpty()) {
            val dummyFilaments = listOf(
                FilamentEntity(
                    name = "PLA Weiß", diameter = 1.75, weight = 1000.00,
                    id = UUID.randomUUID(),
                    manufacturerId = UUID.randomUUID(),
                    materialId = UUID.randomUUID(),
                    color = "Signalblau",
                    price = 17.99
                ),
            )
            filamentDao.insertAll(dummyFilaments)
        }
    }
}
