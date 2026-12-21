package ru.igormayachenkov.fleet.data

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class FridgeRepoFake : FridgeRepo {
    private val dataStateFlow = MutableStateFlow(generateFakeData() )

    override val dataFlow = dataStateFlow.asStateFlow()
}

private fun generateFakeData(): FridgeData {
    val N = 10

    // TIME RANGE
    val interval = 300_000 // 300 seconds
    val timeMin = System.currentTimeMillis()-interval
    var time = timeMin + 1
    val timeStep: Int = interval/N

    // DATA
    var cold  = 4.0f
    var frost = -10.0f
    val tempStep = 2.0f / N
    val data = ArrayList<Fridge>()
    for(i in 1..N){
        data.add(Fridge(
            time = time,
            cold = cold,
            frost= frost,
            engine = 0,
            event = null
        ))
        // Shift values
        time  += timeStep
        cold  += tempStep
        frost += 1.5f * tempStep
    }

    return FridgeData(
        time = LongRange(start = timeMin, endInclusive = time),
        data = data
    )
}