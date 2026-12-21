package ru.igormayachenkov.fleet.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface FridgeRepo {
    // DATA
    val dataFlow : StateFlow<FridgeData>

    // ACTIONS
    suspend fun loadData()

}