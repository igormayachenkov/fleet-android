package ru.igormayachenkov.fleet.data

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface FridgeDao {
    /**
     * Observes list of items.
     * @return all tasks.
     */
    @Query("SELECT * FROM fridge")
    fun observeAll(): Flow<List<Fridge>>

    /**
     * Observes items number
     * @return all tasks.
     */
    @Query("SELECT count(*) FROM fridge")
    fun observeCount(): Flow<Int>

    @Query("SELECT MAX(time) FROM fridge")
    suspend fun maxTime(): Long

    /**
     * Insert or update items in the database. If an item already exists, replace it.
     *
     * @param items the items to be inserted or updated.
     */
    @Insert
    suspend fun insertAll(items: List<Fridge>)

    @Insert
    suspend fun insertOne(item: Fridge)


    @Delete
    suspend fun delete(item: Fridge)

    @Query("SELECT * FROM fridge")
    suspend fun getAll(): List<Fridge>
}