package ru.igormayachenkov.fleet.data

import kotlinx.coroutines.delay

class FridgeNetworkFake : FridgeNetwork {
    override suspend fun downloadChanges(): List<FridgeState> {
        delay(1_000) // loading emulation
        return listOf( FridgeState(System.currentTimeMillis(), 25f, -13f, 1, null) )
    }
}