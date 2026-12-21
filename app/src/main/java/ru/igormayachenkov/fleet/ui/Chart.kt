package ru.igormayachenkov.fleet.ui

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
import ru.igormayachenkov.fleet.ui.drawAxis

@Composable
fun Chart(fridgeData: FridgeData){
    val measurer = rememberTextMeasurer()
    Canvas(modifier = Modifier.fillMaxSize()) {
        // BACKGROUND
        drawRect(color=Color(0xff000000))

        // SCALE
        val t0 = fridgeData.time.start
        val interval = fridgeData.time.last - fridgeData.time.first
        val sx = size.width / interval.toFloat() // about 0.004f
        val sy = - size.height/ 40f // range in degrees

        // DATA
        translate(left = 0f, top = 0.35f * size.height) {
            // Mesh
            drawAxis( 10f*sy,"+10°", measurer)
            drawAxis( 5f*sy,"+5°", measurer)
            drawAxis( 0f," 0°", measurer)
            drawAxis(-5f*sy,"-5°", measurer)
            drawAxis(-10f*sy,"-10°", measurer)
            drawAxis(-15f*sy,"-15°", measurer)
            drawAxis(-20f*sy,"-20°", measurer)
            drawAxis(-25f*sy,"-25°", measurer)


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
            }
        }
    }
}

private fun DrawScope.drawAxis(y:Float, label:String, textMeasurer: TextMeasurer,){
    drawLine(Color.LightGray, Offset(0f, y), Offset(1000_000f, y))
    drawText(textMeasurer, label, Offset(0f, y),
        TextStyle(color = Color.LightGray, fontSize = 16.sp)
    )

}