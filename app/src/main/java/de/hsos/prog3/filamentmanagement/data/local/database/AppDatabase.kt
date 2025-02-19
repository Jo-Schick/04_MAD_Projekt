package de.hsos.prog3.filamentmanagement.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import de.hsos.prog3.filamentmanagement.data.local.dao.FilamentDao
import de.hsos.prog3.filamentmanagement.data.local.dao.ManufacturerDao
import de.hsos.prog3.filamentmanagement.data.local.dao.MaterialDao
import de.hsos.prog3.filamentmanagement.data.local.dao.RollDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

@Database(
    entities = [Manufacturer::class, Material::class, Roll::class, Filament::class],
    version = 7,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun manufacturerDao(): ManufacturerDao
    abstract fun materialDao(): MaterialDao
    abstract fun filamentDao(): FilamentDao
    abstract fun rollDao(): RollDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "filament_database"
                )
                    .fallbackToDestructiveMigration()
                    .addCallback(databaseCallback)
                    .build()
                INSTANCE = instance
                instance
            }
        }


        private val databaseCallback = object : Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    GlobalScope.launch(Dispatchers.IO) {
                        populateDatabase(database)
                    }
                }
            }
        }

        private suspend fun populateDatabase(db: AppDatabase) {
            val manufacturerDao = db.manufacturerDao()
            val materialDao = db.materialDao()
            val rollDao = db.rollDao()

            // Hersteller-Start-Daten
            manufacturerDao.insertManufacturer(Manufacturer(0, "Prusament"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Material4Print"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Extrudr"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Sunlu"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Grauts"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Renkforce"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "BamuLab"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Ultimaker"))
            manufacturerDao.insertManufacturer(Manufacturer(0, "Overture"))


            // Material-Start-Daten
            materialDao.insertMaterial(Material(0, "PLA", density = 1.24, extrusionTemp = 200, bedTemp = 60))
            materialDao.insertMaterial(Material(0, "PETG", density = 1.27, extrusionTemp = 230, bedTemp = 80))
            materialDao.insertMaterial(Material(0, "ABS", density = 1.04, extrusionTemp = 250, bedTemp = 100))

            // Rollen-Start-Daten
            rollDao.insertRoll(Roll(0, "M4P 750g", 215, 750))
            rollDao.insertRoll(Roll(0, "M4P 2000g", 615, 2000))
            rollDao.insertRoll(Roll(0, "Prusa 1000g", 193, 1000))
            rollDao.insertRoll(Roll(0, "Exdrudr 1100g", 260, 1100))
            rollDao.insertRoll(Roll(0, "Prusa 1000g", 193, 1000))
        }
    }
}
