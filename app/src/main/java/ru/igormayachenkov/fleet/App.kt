package ru.igormayachenkov.fleet

import android.app.Application
import android.util.Log
import androidx.room3.Room
import ru.igormayachenkov.fleet.data.FleetDatabase
import ru.igormayachenkov.fleet.data.FridgeNetwork
import ru.igormayachenkov.fleet.data.FridgeNetworkFake
import ru.igormayachenkov.fleet.data.FridgeNetworkImpl
import kotlin.jvm.java

// CUSTOM DI
data class Model(
    val database: FleetDatabase,
    val fridgeNetwork: FridgeNetwork
)
private lateinit var _model: Model
val model : Model get() = _model

class App : Application() {
    companion object{ private const val TAG="myapp.App"}

    override fun onCreate() {
        super.onCreate()
        Log.w(TAG,"onCreate")

        _model = Model(
            // Create database
            database = Room.databaseBuilder(this, FleetDatabase::class.java, "Fleet.db").build(),
            // Network data source
//            fridgeNetwork = FridgeNetworkFake()
            fridgeNetwork = FridgeNetworkImpl("188.120.249.76",8888)
        )
    }
}