package com.example.chatappsample.data.remote

import com.example.chatappsample.domain.model.Message
import com.example.chatappsample.utils.Constants
import com.example.chatappsample.utils.Response
import kotlinx.coroutines.flow.Flow

interface ChatSocketService {

    suspend fun initSession(username: String) : Response<Unit>

    suspend fun sendMessage(message: String)

    fun getMessages() : Flow<Message>

    suspend fun closeSession()

    sealed class EndPoints(val url: String) {
        object ChatSocket : EndPoints(url = "${Constants.BASE_URL_WS}/chat-socket")
    }

}