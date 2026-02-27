package com.example.chatappsample.domain.model

data class Message(
    val username: String,
    val formattedTime: String,
    val text: String,
)