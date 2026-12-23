package ru.igormayachenkov.fleet.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow

interface FridgeRepo {
    // DATA
    // no data

    // ACTIONS
    suspend fun loadData(timeRange: LongRange):List<Fridge>

}