package ru.igormayachenkov.fleet.data

import androidx.room3.Database
import androidx.room3.RoomDatabase

/**
 * The Room Database that contains the Task table.
 *
 * Note that exportSchema should be true in production databases.
 */
@Database(entities = [FridgeState::class], version = 1, exportSchema = false)
abstract class FleetDatabase : RoomDatabase() {

    abstract fun fridgeStateDao(): FridgeStateDao
}
