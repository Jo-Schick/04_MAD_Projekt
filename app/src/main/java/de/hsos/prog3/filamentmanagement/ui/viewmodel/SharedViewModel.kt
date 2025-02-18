package de.hsos.prog3.filamentmanagement.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import de.hsos.prog3.filamentmanagement.data.local.database.AppDatabase
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class SharedViewModel(private val db: AppDatabase) : ViewModel() {
    val manufacturers: LiveData<List<Manufacturer>> = db.manufacturerDao().getAllManufacturers()
    val materials: LiveData<List<Material>> = db.materialDao().getAllMaterials()

    private val _saveState = MutableLiveData<Boolean>()
    val saveState: LiveData<Boolean> get() = _saveState

    fun saveFilament(
        manufacturerId: Int,
        materialType: String?,
        colorHex: String,
        isNewMaterial: Boolean,
        newMaterial: Material?,
        orderLink: String
    ) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val materialDao = db.materialDao()
                val filamentDao = db.filamentDao()

                var materialId = materialDao.getMaterialByType(materialType ?: "")?.id

                if (isNewMaterial && newMaterial != null) {
                    materialId = materialDao.insertMaterial(newMaterial).toInt()
                }

                val filament = Filament(
                    id = 0, // Auto-Increment
                    manufacturerId = manufacturerId,
                    materialId = materialId ?: 0,
                    color = "Black",
                    diameter = 1.75,
                    pricePerKilo = 39.99,
                    colorHex = colorHex,
                    orderLink = orderLink
                )

                filamentDao.insertFilament(filament)

                _saveState.postValue(true) // Erfolg
            } catch (e: Exception) {
                _saveState.postValue(false) // Fehler
            }
        }
    }
}
