package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "material_table")
data class Material(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val type: String,
    val density: Double,
    val extrusionTemp: Int?,
    val bedTemp: Int?,
    val notes: String?
)