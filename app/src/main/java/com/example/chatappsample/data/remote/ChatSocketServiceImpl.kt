package com.example.chatappsample.data.remote

import com.example.chatappsample.data.model.MessageDto
import com.example.chatappsample.domain.model.Message
import com.example.chatappsample.utils.Constants
import com.example.chatappsample.utils.Response
import io.ktor.client.HttpClient
import io.ktor.client.features.websocket.webSocketSession
import io.ktor.client.request.url
import io.ktor.http.cio.websocket.Frame
import io.ktor.http.cio.websocket.WebSocketSession
import io.ktor.http.cio.websocket.close
import io.ktor.http.cio.websocket.readText
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.isActive
import kotlinx.serialization.json.Json

class ChatSocketServiceImpl (private val client: HttpClient) : ChatSocketService {


    var socket : WebSocketSession? = null

    override suspend fun initSession(username: String): Response<Unit> {
        return try {
            socket = client.webSocketSession {
                this.url("${Constants.BASE_URL_WS}/chat-socket?username=$username")
            }
            if (socket?.isActive == true){
                Response.Success(Unit)
            }else{
                Response.Error("Can't establish connection ")
            }
        }catch (e: Exception){
            e.printStackTrace()
            Response.Error(e.localizedMessage ?: "Unknown error")
        }
    }

    override suspend fun sendMessage(message: String) {
        try {
            socket?.send(Frame.Text(message))
        }catch (e: Exception){
            e.printStackTrace()
        }
    }

    override fun getMessages(): Flow<Message> {
        return try {
            socket?.incoming?.receiveAsFlow()?.filter { it is Frame.Text }?.map {
                val json = (it as Frame.Text).readText()
                val messageDto = Json.decodeFromString<MessageDto>(json)
                messageDto.toMessage()
            } ?: emptyFlow()
        }catch (e: Exception){
            e.printStackTrace()
            emptyFlow()
        }
    }

    override suspend fun closeSession() {
        socket?.close()
    }
}