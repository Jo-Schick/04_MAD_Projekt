package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(
    tableName = "roll_table"
)
data class Roll(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val emptyWeight: Int,
    val fullWeight: Int
)