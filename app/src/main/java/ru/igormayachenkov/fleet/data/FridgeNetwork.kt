package ru.igormayachenkov.fleet.data

interface FridgeNetwork {
    /**
     * Download new data from the last loaded time
     */
    suspend fun downloadChanges(from:Long, to:Long?) :  List<FridgeState>
}