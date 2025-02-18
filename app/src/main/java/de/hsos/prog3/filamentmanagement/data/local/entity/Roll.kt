package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "roll_table",
    foreignKeys = [
        ForeignKey(entity = Filament::class, parentColumns = ["id"], childColumns = ["filamentId"], onDelete = ForeignKey.CASCADE)
    ],
    indices = [Index(value = ["filamentId"])]
)
data class Roll(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val filamentId: Int,
    val weightOriginal: Double,
    val weightRemaining: Double,
    val emptyWeight: Double
)