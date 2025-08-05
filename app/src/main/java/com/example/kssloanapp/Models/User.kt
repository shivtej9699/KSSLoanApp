package com.example.kssloanapp.Models

import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST


data class Users(
    val uid: String = "",
    val firstName: String = "",
    val lastName: String = "",
    val emailid: String = "",
    val phoneNumber: String = "",
    val profileImage: String = "" // Base64 format
)

data class LoanFormData(
    val name : String="",
    val user : String="",
    val loanAmount: String = "",
    val monthlyIncome: String = "",
    val nameAsPerPan: String = "",
    val email: String = "",
    val phone: String = "",
    val dob: String = "",
    val panCard: String = "",
    val aadhaar: String = "",
    val gender: String = "",         // e.g., "Male", "Female", "Other"
    val state: String = "",
    val city: String = "",
    val pinCode: String = "",
    val employeeType: String = "",   // e.g., "Salaried", "Self-employed"
    val purpose: String = "",
    val address: String = "",
    val occupation: String="",
    val loanPurpose: String="",
    val documentName: String="",
    val _status: String? = "Processing",
    val age : Int=0,
    val timestamp: Long = 0L,
    var loanId: String? = null,
    val userId: String = "",
    val ConsentGiven: Boolean = false
    
)


interface OpenRouterApi {
    @Headers(
        "Authorization: Bearer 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", // Replace YOUR_API_KEY with your OpenRouter API key
        "Content-Type: application/json"
    )
    @POST("v1/chat/completions")
    suspend fun getChatResponse(@Body request: OpenRouterRequest): OpenRouterResponse
}

data class OpenRouterRequest(
    val model: String = "mistralai/mistral-7b-instruct", // or any free model
    val messages: List<Message>
)

data class Message(
    val role: String,
    val content: String
)

data class OpenRouterResponse(
    val choices: List<Choice>
)

data class Choice(
    val message: Message
)


