package com.example.Website
import com.example.Website.AddCandidateRequest
import com.example.Website.Candidate
import com.example.Website.CreateSessionRequest
import com.example.Website.VoteRequest
import com.example.Website.VoteSession
import com.example.Website.Voter
import jakarta.transaction.Transactional
import org.springframework.stereotype.Service

@Service
class VoteService(
    private val sessionRepo: VoteSessionRepository,
    private val candidateRepo: CandidateRepository,
    private val voterRepo: VoterRepository
) {
    fun createSession(req: CreateSessionRequest): VoteSession {
        val session = VoteSession(title = req.title)
        return sessionRepo.save(session)
    }


    fun addCandidate(sessionId: Long, req: AddCandidateRequest): Candidate {
        val session = sessionRepo.findById(sessionId).orElseThrow { RuntimeException("Session not found") }
        val candidate = Candidate(name = req.name, sessionId = session.id)
        return candidateRepo.save(candidate)
    }


    fun getCandidates(sessionId: Long): List<Candidate> = candidateRepo.findAllBySessionId(sessionId)


    @Transactional
    fun startSession(sessionId: Long): VoteSession {
        val session = sessionRepo.findById(sessionId).orElseThrow { RuntimeException("Session not found") }
        session.active = true
        return sessionRepo.save(session)
    }


    @Transactional
    fun castVote(token: String, req: VoteRequest, identifier: String) {
        val session = sessionRepo.findByPublicToken(token) ?: throw RuntimeException("Session not found")
        if (!session.active) throw RuntimeException("Session not active")


        if (voterRepo.existsBySessionIdAndIdentifier(session.id, identifier))
            throw RuntimeException("Already voted")


        val candidate = candidateRepo.findById(req.candidateId).orElseThrow { RuntimeException("Candidate not found") }
        if (candidate.sessionId != session.id) throw RuntimeException("Candidate not in this session")


        candidate.votes += 1
        candidateRepo.save(candidate)


        voterRepo.save(Voter(sessionId = session.id, identifier = identifier))
    }


    fun getResults(sessionId: Long): List<Candidate> = candidateRepo.findAllBySessionId(sessionId)


    @Transactional
    fun stopSession(sessionId: Long) {
        val session = sessionRepo.findById(sessionId).orElseThrow { RuntimeException("Session not found") }
        session.active = false
        sessionRepo.save(session)
    }
}