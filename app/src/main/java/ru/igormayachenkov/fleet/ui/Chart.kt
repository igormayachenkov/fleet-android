package ru.igormayachenkov.fleet.ui

import android.icu.util.Calendar
import android.nfc.Tag
import android.util.Log
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.text.TextMeasurer
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import ru.igormayachenkov.fleet.data.FridgeData
import java.util.Date

private const val TAG="myapp.Chart"

@Composable
fun Chart(fridgeData: FridgeData){
    val measurer = rememberTextMeasurer()
    Canvas(modifier = Modifier.fillMaxSize()) {
        // BACKGROUND
        drawRect(color=Color(0xff000000))

        // SCALE
        val t0 = fridgeData.time.first
        val interval = fridgeData.time.last - fridgeData.time.first
        val sx = size.width / interval.toFloat() // about 0.004f
        val sy = - size.height/ 40f // range in degrees

        // DATA
        translate(left = 0f, top = 0.35f * size.height) {
            // Horizontal lines
            drawHorizontalLine( 10f*sy,"+10°", measurer)
            drawHorizontalLine( 5f*sy,"+5°", measurer)
            drawHorizontalLine( 0f," 0°", measurer)
            drawHorizontalLine(-5f*sy,"-5°", measurer)
            drawHorizontalLine(-10f*sy,"-10°", measurer)
            drawHorizontalLine(-15f*sy,"-15°", measurer)
            drawHorizontalLine(-20f*sy,"-20°", measurer)
            drawHorizontalLine(-25f*sy,"-25°", measurer)

            // Vertical (hour) lines
            var t = t0/3_600_000*3_600_000 // it cuts the tail (minutes)
            val calendar = Calendar.getInstance()
            while(t<fridgeData.time.last){
                // Hour line
                val x = sx * (t-t0).toFloat()
                if(x>0) drawVerticalLine(x, Color.DarkGray)

                // Hour label
                calendar.timeInMillis = t
                val h = calendar.get(Calendar.HOUR_OF_DAY)
                Log.d(TAG, "hour: $h")
                drawText(measurer, h.toString(), Offset(x, 0f),
                    TextStyle(color = Color.Gray, fontSize = 10.sp)
                )

                // Shift hour
                t+=3_600_000
            }


            // Cold
            var coldPrev:Offset?=null
            var frostPrev: Offset?=null
            fridgeData.data.forEach { frige->
                // Time (x-axis)
                val x = sx * (frige.time-t0).toFloat()

                // Cold
                frige.cold?.let {cold->
                    val coldPt = Offset(x, sy * cold)
                    //drawLine(Color.Red, Offset(x, 0f), coldPt, strokeWidth = 3f)
                    coldPrev?.let {
                        drawLine(Color.Red, it, coldPt, strokeWidth = 5f)
                    }
                    coldPrev = coldPt
                }

                // Frost
                frige.frost?.let {frost->
                    val frostPt = Offset(x, sy * frost)
                    //drawLine(Color.Green, Offset(x, 0f), frostPt, strokeWidth = 3f)
                    frostPrev?.let {
                        drawLine(Color(0xFF87CEEB), it, frostPt, strokeWidth = 5f)
                    }
                    frostPrev = frostPt
                }

                // Event
                frige.event?.let{ event->
                    drawVerticalLine(x, color=when(event){
                        "on"  -> Color.Blue
                        "off" -> Color.Red
                        "start" -> Color.Yellow
                        else -> Color.Gray
                    })
                }
            }
        }
    }
}

private fun DrawScope.drawHorizontalLine(y:Float, label:String, textMeasurer: TextMeasurer,){
    drawLine(Color.LightGray, Offset(0f, y), Offset(1000_000f, y))
    drawText(textMeasurer, label, Offset(0f, y),
        TextStyle(color = Color.LightGray, fontSize = 16.sp)
    )
}
private fun DrawScope.drawVerticalLine(x:Float, color:Color){
    drawLine(color, Offset(x, -2000f), Offset(x, 2000f))
}