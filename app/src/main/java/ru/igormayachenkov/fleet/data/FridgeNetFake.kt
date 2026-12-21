package ru.igormayachenkov.fleet.data

import kotlinx.coroutines.delay

class FridgeNetFake : FridgeNet {
    override suspend fun downloadChanges(from: Long, to: Long?): List<Fridge> {
        delay(1_000) // loading emulation
        return listOf( Fridge(System.currentTimeMillis(), 25f, -13f, 1, null) )
    }
}