package ru.igormayachenkov.fleet.data

import android.util.Log
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class FridgeRepoImpl(
    val fridgeNet: FridgeNet
)  : FridgeRepo {
    companion object{ private const val TAG="myapp.FridgeRepo"}

    // DATA
    private val dataStateFlow = MutableStateFlow(generateInitialData() )
    override val dataFlow = dataStateFlow.asStateFlow()

    // ACTIONS
    override suspend fun loadData() {
        val state = dataStateFlow.value
        try{
            // Load data accordint to the time range
            val data = fridgeNet.downloadChanges(
                from = state.time.first,
                to   = state.time.last
            )
            Log.w(TAG, "data: $data")

            // Update state
            dataStateFlow.emit(state.copy(data=data))

        } catch (e: Exception) {
            Log.e(TAG, "load", e)
        }

    }
}

//--------------------------------------------------------------------------------------------------
// UTILS
private fun generateInitialData(): FridgeData {
    val interval = 3_600_000 * 12

    // TIME RANGE
    val timeMax = System.currentTimeMillis() + 600_000
    val timeMin = timeMax - interval
    return FridgeData(
        time = LongRange(start = timeMin, endInclusive = timeMax),
        data = emptyList()
    )
}