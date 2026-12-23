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

    // ACTIONS
    override suspend fun loadData(timeRange: LongRange):List<Fridge> {
        //try{
            // Load data according to the time range
            val data = fridgeNet.downloadChanges(
                from = timeRange.first,
                to   = timeRange.last
            )
            Log.w(TAG, "data: $data")

            // Update state
            //dataStateFlow.emit(state.copy(data=data))

            return data

//        } catch (e: Exception) {
//            Log.e(TAG, "load", e)
//        }
    }
}

//--------------------------------------------------------------------------------------------------
// UTILS