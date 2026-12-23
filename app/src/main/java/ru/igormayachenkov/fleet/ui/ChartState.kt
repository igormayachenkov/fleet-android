package ru.igormayachenkov.fleet.ui

import ru.igormayachenkov.fleet.data.Fridge

data class ChartState(
    val timeRange: LongRange,
    val data : List<Fridge>
)
