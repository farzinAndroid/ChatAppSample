package com.example.chatappsample.data.model

import android.icu.text.DateFormat
import com.example.chatappsample.domain.model.Message
import kotlinx.serialization.Serializable
import java.util.Date

@Serializable
data class MessageDto(
    val username: String,
    val text: String,
    val timestamp: Long,
    val id: String
){
    fun toMessage() : Message{

        val date = Date(timestamp)
        val formattedTimeStamp = DateFormat.getDateInstance(DateFormat.DEFAULT).format(date)

        return Message(
            formattedTime = formattedTimeStamp,
            text = text,
            username = username
        )
    }
}
