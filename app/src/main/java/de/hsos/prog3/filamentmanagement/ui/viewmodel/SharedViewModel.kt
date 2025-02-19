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
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SharedViewModel(private val db: AppDatabase) : ViewModel() {
    val manufacturers: LiveData<List<Manufacturer>> = db.manufacturerDao().getAllManufacturers().asLiveData()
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

                var materialId = materialDao.getMaterialByType(material ?: "").first()?.id
                var manufacturerId = manufacturerDao.getManufacturerByName(manufacturer ?: "").first()?.id
                var rollId = rollDao.getRollByName(roll ?: "").first()?.id

                if (isNewMaterial && newMaterial != null) {
                    materialId = materialDao.insertMaterial(newMaterial).toInt()
                }

                if (isNewManufacturer && newManufacturer != null) {
                   manufacturerId = manufacturerDao.insertManufacturer(newManufacturer).toInt()
                }

                if (isNewRoll && newRoll != null) {
                    rollId = rollDao.insertRoll(newRoll).toInt()
                }

                val filament = Filament(
                    id = 0,
                    manufacturerId = manufacturerId ?: 0,
                    materialId = materialId ?: 0,
                    rollId = rollId ?: 0,
                    color = color,
                    diameter = 1.75,
                    pricePerKilo = 39.99,
                    colorHex = colorHex,
                    orderLink = orderLink
                )

                filamentDao.insertFilament(filament)

                _saveState.postValue(true)
            } catch (e: Exception) {
                _saveState.postValue(false)
            }
        }
    }
}
