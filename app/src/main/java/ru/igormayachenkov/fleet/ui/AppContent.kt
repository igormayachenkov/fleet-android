package ru.igormayachenkov.fleet.ui

import android.util.Log
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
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
import kotlinx.coroutines.launch
import ru.igormayachenkov.fleet.model
import ru.igormayachenkov.fleet.ui.theme.CathouseTheme

private const val TAG="myapp.AppContent"

@Composable
fun AppContent(){
    // Returns a scope that's cancelled when F is removed from composition
    val coroutineScope = rememberCoroutineScope()
    //val dao = remember { model.database.fridgeDao() }
    //val fridgeStates by database.fridgeStateDao().observeAll().collectAsState(emptyList())
    val fridgeData by model.fridgeRepo.dataFlow.collectAsState()

    CathouseTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Column(modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize())
            {

                // Graph row
                Column(Modifier.weight(1f).fillMaxWidth()) {
                    Text(text = "Fridge data size: ${fridgeData.data.size}")
                    Text(text = fridgeData.toString())
                }

                // Controls row
                Column(Modifier.weight(1f).fillMaxWidth()) {
                    Button(onClick = {
//                        coroutineScope.launch {
//                            try {
//                                val maxTime = dao.maxTime()
//                                val changes = model.fridgeNetwork.downloadChanges(
//                                    from = maxTime,//System.currentTimeMillis() - 300_000,
//                                    to = null
//                                )
//                                Log.w(TAG, "changes: $changes")
//                                dao.insertAll(changes)
//                            } catch (e: Exception) {
//                                Log.e(TAG, "load", e)
//                            }
//                        }
                    }) {
                        Text("Load changes")
                    }
                }
            }
        }
    }
}