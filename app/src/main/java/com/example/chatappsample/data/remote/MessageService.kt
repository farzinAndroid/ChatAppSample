package com.example.chatappsample.data.remote

import com.example.chatappsample.domain.model.Message
import javax.inject.Inject

class MessageService @Inject constructor(private val  messageApi: MessageApi) {

    fun getMessages() : List<Message>{
        return messageApi.getMessages().map { it.toMessage() }
    }

}