package ru.igormayachenkov.fleet.data

data class FridgeData(
    val time : LongRange,
    val data : List<Fridge> // fridge states in the time range
)