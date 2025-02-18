package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "filament_table",
    foreignKeys = [
        ForeignKey(entity = Manufacturer::class, parentColumns = ["id"], childColumns = ["manufacturerId"]),
        ForeignKey(entity = Material::class, parentColumns = ["id"], childColumns = ["materialId"])
    ],
    indices = [Index(value = ["manufacturerId"]), Index(value = ["materialId"])]
)
data class Filament(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val manufacturerId: Int,
    val materialId: Int,
    val color: String,
    val colorHex: String,
    val diameter: Double,
    val pricePerKilo: Double?,
    val orderLink: String
)