package ru.igormayachenkov.fleet.data

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext
import java.net.InetSocketAddress
import java.net.Socket

class FridgeNetworkImpl(
    val host: String,
    val port: Int
) : FridgeNetwork {
    companion object{ private const val TAG="myapp.FridgeNetImpl"}

    override suspend fun downloadChanges(): List<FridgeState> {
        withContext(Dispatchers.IO){
            val socket = Socket()
            try {
                // Get address
                val socketAddress = InetSocketAddress(host, port)

                // Connect
                socket.connect(socketAddress)
                Log.d(TAG,"socket connected")

                // Send
                val request: ByteArray = "hello".toByteArray(Charsets.UTF_8)
                socket.getOutputStream().write(request)
                Log.d(TAG,"request is sent")

                // Receive
                val response: ByteArray = ByteArray(100)
                val n = socket.getInputStream().read(response)
                Log.d(TAG,"$n bytes is received: '${response.decodeToString(endIndex = n)}'")

                delay(1000)

            }catch(e: Exception){
                Log.e(TAG,"downloadChanges",e)
            }
            // Close the socket
            socket.close()
        }
        return emptyList()
    }
}