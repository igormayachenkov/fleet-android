package ru.igormayachenkov.fleet.ui

import android.util.Log
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.map
import ru.igormayachenkov.fleet.data.FridgeRepo
import ru.igormayachenkov.fleet.model


class ChartViewModel(val fridgeRepo: FridgeRepo) {
    companion object{ private const val TAG="myapp.ChartVM"}

    // DATA
    val stateFlow = MutableStateFlow<ChartState>(
        ChartState(
            timeRange = generateInitialTimeRange(),
            data = emptyList()
        )
    )

    // ACTIONS
    suspend fun reloadData(){
        Log.d(TAG,"reloadData")
        try {
            val data = fridgeRepo.loadData(stateFlow.value.timeRange)
            stateFlow.emit(stateFlow.value.copy(data=data))
        }catch(e: Exception){
            Log.e(TAG,"reloadData error")
        }
    }
    fun setTimeRange(timeRange: LongRange){
        // TODO implement
    }
}

//--------------------------------------------------------------------------------------------------
// UTILS
private fun generateInitialTimeRange(): LongRange {
    val interval = 3_600_000 * 12

    // TIME RANGE
    val timeMax = System.currentTimeMillis() + 600_000
    val timeMin = timeMax - interval
    return LongRange(start = timeMin, endInclusive = timeMax)
}