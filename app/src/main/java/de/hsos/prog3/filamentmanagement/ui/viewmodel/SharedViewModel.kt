package de.hsos.prog3.filamentmanagement.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

class SharedViewModel(private val db: AppDatabase) : ViewModel() {
    val manufacturers: LiveData<List<Manufacturer>> =
        db.manufacturerDao().getAllManufacturers().asLiveData()
    val materials: LiveData<List<Material>> = db.materialDao().getAllMaterials().asLiveData()
    val rolls: LiveData<List<Roll>> = db.rollDao().getAllRolls().asLiveData()

    private val _saveState = MutableLiveData<Boolean>()
//    val saveState: LiveData<Boolean> get() = _saveState

    fun saveFilament(
        manufacturer: String?,
        material: String?,
        roll: String?,
        color: String,
        colorHex: String,
        isNewManufacturer: Boolean,
        newManufacturer: Manufacturer?,
        isNewRoll: Boolean,
        newRoll: Roll?,
        isNewMaterial: Boolean,
        newMaterial: Material?,
        orderLink: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val materialDao = db.materialDao()
                val filamentDao = db.filamentDao()
                val manufacturerDao = db.manufacturerDao()
                val rollDao = db.rollDao()

                val materialId = getOrInsertId(
                    isNewMaterial, newMaterial,
                    { materialDao.insertMaterial(it).toInt() },
                    { materialDao.getMaterialByType(material ?: "").firstOrNull()?.id }
                )

                val manufacturerId = getOrInsertId(
                    isNewManufacturer, newManufacturer,
                    { manufacturerDao.insertManufacturer(it).toInt() },
                    { manufacturerDao.getManufacturerByName(manufacturer ?: "").firstOrNull()?.id }
                )

                val rollId = getOrInsertId(
                    isNewRoll, newRoll,
                    { rollDao.insertRoll(it).toInt() },
                    { rollDao.getRollByName(roll ?: "").firstOrNull()?.id }
                )

                // Falls die Rolle nicht gefunden wird, verhindere Absturz
                val rollWeight = rollDao.getRollById(rollId).firstOrNull()?.fullWeight ?: 0


                val filament = Filament(
                    id = 0,
                    manufacturerId = manufacturerId,
                    materialId = materialId,
                    rollId = rollId,
                    color = color,
                    diameter = 1.75,
                    pricePerKilo = 39.99,
                    colorHex = colorHex,
                    orderLink = orderLink,
                    weightRemaining = rollWeight
                )

                filamentDao.insertFilament(filament)
                _saveState.postValue(true)

            } catch (e: Exception) {
                _saveState.postValue(false)
            }
        }
    }

    private suspend fun <T> getOrInsertId(
        isNew: Boolean,
        newItem: T?,
        insertFunction: suspend (T) -> Int,
        getIdFunction: suspend () -> Int?
    ): Int {
        return if (isNew && newItem != null) {
            insertFunction(newItem)
        } else {
            getIdFunction() ?: throw IllegalStateException("Item not found!")
        }
    }
}