package ru.igormayachenkov.fleet.data

interface FridgeNetwork {
    suspend fun downloadChanges() :  List<FridgeState>
}