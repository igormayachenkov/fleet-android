package ru.igormayachenkov.fleet

import android.app.Application
import android.util.Log
import androidx.room3.Room
import ru.igormayachenkov.fleet.data.FleetDatabase
import kotlin.jvm.java

private lateinit var _database: FleetDatabase
val database : FleetDatabase get() = _database

class App : Application() {
    companion object{ private const val TAG="myapp.App"}

    override fun onCreate() {
        super.onCreate()
        Log.w(TAG,"onCreate")

        // Create database
        _database = Room.databaseBuilder(this, FleetDatabase::class.java, "Fleet.db").build()


    }
}