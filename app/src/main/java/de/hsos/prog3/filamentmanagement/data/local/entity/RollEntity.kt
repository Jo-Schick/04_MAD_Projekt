package de.hsos.prog3.filamentmanagement.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import java.util.UUID
import java.time.LocalDateTime

@Entity(
    tableName = "rolls",
    foreignKeys = [
        ForeignKey(entity = FilamentEntity::class, parentColumns = ["id"], childColumns = ["filamentId"]),
        ForeignKey(entity = UserEntity::class, parentColumns = ["id"], childColumns = ["ownerId"])
    ],
    indices = [Index(value = ["filamentId"]), Index(value = ["ownerId"])]
)
data class RollEntity(
    @PrimaryKey val id: UUID = UUID.randomUUID(),
    val filamentId: UUID,
    val ownerId: UUID,
    val weightRemaining: Double,
    val lastUsed: LocalDateTime?
)