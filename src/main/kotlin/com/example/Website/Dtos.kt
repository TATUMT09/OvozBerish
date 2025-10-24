package com.example.Website



data class CreateSessionRequest(
    val title: String
)


// ----------------------------
// dto/AddCandidateRequest.kt
// ----------------------------


data class AddCandidateRequest(
    val name: String
)


// ----------------------------
// dto/VoteRequest.kt
// ----------------------------


data class VoteRequest(
    val candidateId: Long
)