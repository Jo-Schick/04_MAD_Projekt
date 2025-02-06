package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(
    tableName = "filaments",
    foreignKeys = [
        ForeignKey(entity = ManufacturerEntity::class, parentColumns = ["id"], childColumns = ["manufacturerId"]),
        ForeignKey(entity = MaterialEntity::class, parentColumns = ["id"], childColumns = ["materialId"])
    ],
    indices = [Index(value = ["manufacturerId"]), Index(value = ["materialId"])]
)
data class FilamentEntity(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    val name: String,
    val manufacturerId: UUID,
    val materialId: UUID,
    val color: String,
    val diameter: Double,
    val weight: Double,
    val price: Double
)