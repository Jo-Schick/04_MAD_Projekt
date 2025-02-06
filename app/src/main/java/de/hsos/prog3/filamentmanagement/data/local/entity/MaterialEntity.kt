package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "materials")
data class MaterialEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val density: Double,
    val extrusionTemp: Int,
    val bedTemp: Int?,
    val notes: String?
)