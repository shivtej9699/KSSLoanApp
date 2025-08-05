package com.example.kssloanapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kssloanapp.Models.Message
import com.example.kssloanapp.Models.OpenRouterApi
import com.example.kssloanapp.Models.OpenRouterRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class ChatViewModel : ViewModel() {

    private val _messages = MutableStateFlow<List<Pair<String, Boolean>>>(emptyList())
    val messages = _messages.asStateFlow()

    private val api: OpenRouterApi

    init {
        val retrofit = Retrofit.Builder()
            .baseUrl("https://openrouter.ai/api/") // Must end with /
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        api = retrofit.create(OpenRouterApi::class.java)
    }

    fun sendMessage(message: String) {
        _messages.value += (message to true)

        viewModelScope.launch {
            try {
                val request = OpenRouterRequest(
                    messages = listOf(
                        Message(role = "user", content = message)
                    )
                )

                val response = api.getChatResponse(request)
                val reply = response.choices.firstOrNull()?.message?.content ?: "No response"
                _messages.value += (reply to false)
            } catch (e: Exception) {
                _messages.value += ("Error: ${e.message}" to false)
            }
        }
    }
}
