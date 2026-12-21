package ru.igormayachenkov.fleet.data

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONException
import org.json.JSONObject
import java.net.InetSocketAddress
import java.net.Socket

class FridgeNetImpl(
    val host: String,
    val port: Int
) : FridgeNet {
    companion object{ private const val TAG="myapp.FridgeNetImpl"}

    override suspend fun downloadChanges(from: Long, to: Long?): List<Fridge> {
        var requestStr = "fhome_get from:$from"
        if(to!=null) requestStr  += " to:$to"

        val result = ArrayList<Fridge>()

        withContext(Dispatchers.IO){
            val socket = Socket()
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
            val input = socket.getInputStream()
            //val response = ByteArray(1_000_000)
            val bufSIZE = 1_000_000
            val response = ByteArray(bufSIZE) // buffer
            var len = 0
            while(true) {
                val n = input.read(response,len,bufSIZE-len)
                if(n<0) break
                len += n
                Log.d(TAG, "$n bytes is received (total: $len)")
            }

            // Close the socket
            socket.close()

            // Parse to string
            val responseStr = response.decodeToString(endIndex = len)
            Log.d(TAG,"string: $responseStr")

            // Parse to JSON
            val json = JSONObject(responseStr)
            //Log.d(TAG,"JSON:   $json")

            // Parse the result data
            if(json.has("error"))
                throw Exception(json.getString("error"))
            json.getJSONArray("data").let{ data ->
                for(i in 0 until data.length()){
                    data.getJSONArray(i).apply {
                        result.add( Fridge(
                            time  = getLong     (0),
                            cold  = floatOrNull (1),
                            frost = floatOrNull (2),
                            engine= intOrNull   (3),
                            event = stringOrNull(4)
                        ))
                    }
                }
            }
        }
        return result
    }
}

private fun JSONArray.floatOrNull(index: Int) : Float? =
    optDouble(index).let{
        if(it.isNaN()) null else it.toFloat()
    }

private fun JSONArray.intOrNull(index: Int) : Int? = try{  getInt(index) }catch(_: JSONException){ null }
private fun JSONArray.stringOrNull(index: Int) : String? {
    val str = optString(index)
    return if(str=="null") null else str
}