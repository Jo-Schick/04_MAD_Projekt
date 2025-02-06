package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "manufacturers")
data class ManufacturerEntity(
    @PrimaryKey val id: Int,
    val name: String,
    val country: String?,
    val website: String?
)