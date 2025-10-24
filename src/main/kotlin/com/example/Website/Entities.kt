package com.example.Website

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id

@Entity
data class VoteSession(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val title: String,
    var active: Boolean = true,
    val publicToken: String = java.util.UUID.randomUUID().toString().substring(0,8)

)
@Entity
data class Candidate(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val name: String,
    val sessionId: Long,
    var votes: Int = 0
)
@Entity
data class Voter(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,
    val sessionId: Long,
    val identifier: String // yoki token
)

