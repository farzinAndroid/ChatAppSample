package com.example.chatappsample.data.remote

import com.example.chatappsample.data.model.MessageDto
import retrofit2.http.GET


interface MessageApi {


    @GET("/messages")
    fun getMessages() : List<MessageDto>

}