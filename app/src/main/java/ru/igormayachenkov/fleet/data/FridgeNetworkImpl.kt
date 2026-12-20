package ru.igormayachenkov.fleet.data

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.net.InetSocketAddress
import java.net.Socket

class FridgeNetworkImpl(
    val host: String,
    val port: Int
) : FridgeNetwork {
    companion object{ private const val TAG="myapp.FridgeNetImpl"}

    override suspend fun downloadChanges(from: Long, to: Long?): List<FridgeState> {
        var requestStr = "fhome_get from:$from"
        if(to!=null) requestStr  += " to:$to"

        val result = ArrayList<FridgeState>()

        withContext(Dispatchers.IO){
            val socket = Socket()
            //try {
                // Get address
                val socketAddress = InetSocketAddress(host, port)

                // Connect
                socket.connect(socketAddress)
                Log.d(TAG,"socket connected")

                // Send
                val request:ByteArray = requestStr.toByteArray(Charsets.UTF_8)
                socket.getOutputStream().write(request)
                Log.d(TAG,"request is sent")

                // Receive
                //val response = ByteArray(1_000_000)
                val response = ByteArray(1_000_000)
                val n = socket.getInputStream().read(response)
                val responseStr = response.decodeToString(endIndex = n)
                Log.d(TAG,"$n bytes is received: '$responseStr'")

                // Close the socket
                socket.close()

                // Parse to JSON
                val json = JSONObject(responseStr)
                Log.d(TAG,"JSON: $json")

                // Parse the result data
                if(json.has("error"))
                    throw Exception(json.getString("error"))
                json.getJSONArray("data").let{ data ->
                    for(i in 0 until data.length()){
                        data.getJSONArray(i).apply {
                            result.add( FridgeState(
                                time  = getLong     (0),
                                cold  = floatOrNull (1),
                                frost = floatOrNull (2),
                                engine= intOrNull   (3),
                                event = stringOrNull(4)
                            ))
                        }
                    }
                }

                //delay(1000)

//            }catch(e: Exception){
//                Log.e(TAG,"downloadChanges",e)
//            }
        }
        return result
    }
}

private fun JSONArray.floatOrNull(index: Int) : Float? =
    optDouble(index).let{
        if(it.isNaN()) null else it.toFloat()
    }

private fun JSONArray.intOrNull(index: Int) : Int? = try{  getInt(index) }catch(_: JSONException){ null }
private fun JSONArray.stringOrNull(index: Int) : String? = try{  getString(index) }catch(_: JSONException){ null }
