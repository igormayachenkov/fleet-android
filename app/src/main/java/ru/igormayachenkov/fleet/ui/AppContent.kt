package ru.igormayachenkov.fleet.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import ru.igormayachenkov.fleet.data.FridgeState
import ru.igormayachenkov.fleet.model
import ru.igormayachenkov.fleet.ui.theme.CathouseTheme
import kotlin.coroutines.coroutineContext

@Composable
fun AppContent(){
    // Returns a scope that's cancelled when F is removed from composition
    val coroutineScope = rememberCoroutineScope()
    val dao = remember { model.database.fridgeStateDao() }
    //val fridgeStates by database.fridgeStateDao().observeAll().collectAsState(emptyList())
    val fridgeSize by dao.observeCount().collectAsState(0)
    CathouseTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Column(modifier = Modifier.padding(innerPadding)) {

                Text(text = "Fridge table size: $fridgeSize")

                Button(onClick = {
                    coroutineScope.launch {
                        val changes = model.fridgeNetwork.downloadChanges()
                        dao.insertAll(changes)
                    }
                }) {
                    Text("Insert random")
                }

            }
        }
    }
}