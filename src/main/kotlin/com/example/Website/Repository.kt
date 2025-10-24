package com.example.Website
import com.example.Website.Candidate
import com.example.Website.VoteSession
import com.example.Website.Voter
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface VoteSessionRepository : JpaRepository<VoteSession, Long> {
    fun findByPublicToken(token: String): VoteSession?
}


// ----------------------------
// repository/CandidateRepository.kt
// ----------------------------





@Repository
interface CandidateRepository : JpaRepository<Candidate, Long> {
    fun findAllBySessionId(sessionId: Long): List<Candidate>
}


// ----------------------------
// repository/VoterRepository.kt
// ----------------------------





@Repository
interface VoterRepository : JpaRepository<Voter, Long> {
    fun existsBySessionIdAndIdentifier(sessionId: Long, identifier: String): Boolean
}