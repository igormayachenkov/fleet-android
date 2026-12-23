package ru.igormayachenkov.fleet.ui

import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.geometry.Offset
import ru.igormayachenkov.fleet.model
import ru.igormayachenkov.fleet.ui.theme.CathouseTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.launch

private const val TAG="myapp.AppContent"

@Composable
fun AppContent(){
    val chartViewModel: ChartViewModel = remember { ChartViewModel(model.fridgeRepo) }
    // Returns a scope that's cancelled when F is removed from composition
    val coroutineScope = rememberCoroutineScope()
    //val dao = remember { model.database.fridgeDao() }
    //val fridgeStates by database.fridgeStateDao().observeAll().collectAsState(emptyList())
    val chartState by chartViewModel.stateFlow.collectAsState()

    CathouseTheme {
        Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
            Column(modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize())
            {
                // Title row
                //Text(text = "Fridge data size: ${fridgeData.data.size}")

                // Chart row
                Box(Modifier.weight(2f).fillMaxWidth()) {
                    Chart(chartState)
                }

                // Controls row
                Column(Modifier.fillMaxWidth()) {
                    Button(onClick = {
                        coroutineScope.launch {
                            chartViewModel.reloadData()
                        }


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

