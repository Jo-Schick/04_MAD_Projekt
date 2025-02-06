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
import de.hsos.prog3.filamentmanagement.data.local.dao.UserDao
import de.hsos.prog3.filamentmanagement.data.local.entity.Filament
import de.hsos.prog3.filamentmanagement.data.local.entity.Manufacturer
import de.hsos.prog3.filamentmanagement.data.local.entity.Material
import de.hsos.prog3.filamentmanagement.data.local.entity.Roll
import de.hsos.prog3.filamentmanagement.data.local.entity.User
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch

@Database(
    entities = [User::class, Manufacturer::class, Material::class, Roll::class, Filament::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun manufacturerDao(): ManufacturerDao
    abstract fun materialDao(): MaterialDao
    abstract fun filamentDao(): FilamentDao
    abstract fun rollDao(): RollDao
    abstract fun userDao(): UserDao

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
                    /*.addCallback(databaseCallback)*/
                    .build()
                INSTANCE = instance
                instance
            }
        }


        // ----- For Production: Set Default Materials, Manufacturers etc -----

        /*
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
            val filamentDao = db.filamentDao()

            // Hersteller-Dummy-Daten
            val manufacturer1 = Manufacturer(1, "Prusament")
            val manufacturer2 = Manufacturer(2, "eSun")
            val manufacturer3 = Manufacturer(3, "ColorFabb")
            manufacturerDao.insertManufacturer(manufacturer1)
            manufacturerDao.insertManufacturer(manufacturer2)
            manufacturerDao.insertManufacturer(manufacturer3)

            // Material-Dummy-Daten
            val material1 = Material(1, "PLA", density = 1.24, extrusionTemp = 200, bedTemp = 60, notes = "Leicht zu drucken")
            val material2 = Material(2, "PETG", density = 1.27, extrusionTemp = 230, bedTemp = 80, notes = "Zäh, temperaturbeständig")
            val material3 = Material(3, "ABS", density = 1.04, extrusionTemp = 250, bedTemp = 100, notes = "Schlagfest, aber benötigt beheizte Kammer")
            materialDao.insertMaterial(material1)
            materialDao.insertMaterial(material2)
            materialDao.insertMaterial(material3)

            // Filament-Dummy-Daten
            val filament1 = Filament(id = 1, manufacturerId = 1, materialId = 1, color = "Galaxy Black", diameter = 1.75, pricePerKilo = 39.99)
            val filament2 = Filament(id = 2, manufacturerId = 2, materialId = 2, color = "Transparent Blue", diameter = 1.75, pricePerKilo = 29.99)
            val filament3 = Filament(id = 3, manufacturerId = 3, materialId = 3, color = "Neon Orange", diameter = 2.85, pricePerKilo = 34.99)
            val filament4 = Filament(id = 4, manufacturerId = 1, materialId = 2, color = "Clear White", diameter = 1.75, pricePerKilo = 32.50)
            val filament5 = Filament(id = 5, manufacturerId = 2, materialId = 3, color = "Carbon Black", diameter = 1.75, pricePerKilo = 44.99)
            filamentDao.insertFilament(filament1)
            filamentDao.insertFilament(filament2)
            filamentDao.insertFilament(filament3)
            filamentDao.insertFilament(filament4)
            filamentDao.insertFilament(filament5)
        }
        */
    }
}
