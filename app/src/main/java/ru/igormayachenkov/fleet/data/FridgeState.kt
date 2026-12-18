package ru.igormayachenkov.fleet.data

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "fridge")
data class FridgeState (
    @PrimaryKey val time: Long,
    val cold  : Float?,
    val frost : Float?,
    val engine: Int?,
    val event : String?
)