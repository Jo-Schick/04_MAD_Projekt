package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "roll_table",
    foreignKeys = [
        ForeignKey(entity = Filament::class, parentColumns = ["id"], childColumns = ["filamentId"], onDelete = ForeignKey.CASCADE),
        ForeignKey(entity = User::class, parentColumns = ["id"], childColumns = ["ownerId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["filamentId"]), Index(value = ["ownerId"])]
)
data class Roll(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val filamentId: Int,
    val ownerId: Int,
    val weightRemaining: Double,
    val emptyWeight: Double
)