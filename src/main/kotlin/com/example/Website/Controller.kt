package com.example.Website
import jakarta.servlet.http.HttpServletRequest
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api")
class VoteController(private val service: VoteService) {


    @PostMapping("/admin/session/create")
    fun createSession(@RequestBody req: CreateSessionRequest): ResponseEntity<Map<String, Any>> {
        val session = service.createSession(req)
        return ResponseEntity.ok(mapOf("sessionId" to session.id, "publicToken" to session.publicToken))
    }


    @PostMapping("/admin/session/{sessionId}/candidate/add")
    fun addCandidate(@PathVariable sessionId: Long, @RequestBody req: AddCandidateRequest): ResponseEntity<Candidate> {
        val candidate = service.addCandidate(sessionId, req)
        return ResponseEntity.ok(candidate)
    }


    @PostMapping("/admin/session/{sessionId}/start")
    fun startSession(@PathVariable sessionId: Long): ResponseEntity<Map<String, Any>> {
        val session = service.startSession(sessionId)
        return ResponseEntity.ok(mapOf("message" to "Session started", "link" to "/vote/${session.publicToken}"))
    }


    @PostMapping("/vote/{token}")
    fun vote(@PathVariable token: String, @RequestBody req: VoteRequest, servletRequest: HttpServletRequest): ResponseEntity<Map<String, String>> {
        val identifier = servletRequest.remoteAddr
        service.castVote(token, req, identifier)
        return ResponseEntity.ok(mapOf("message" to "Vote registered"))
    }


    @GetMapping("/session/{sessionId}/results")
    fun results(@PathVariable sessionId: Long): ResponseEntity<List<Candidate>> {
        val results = service.getResults(sessionId)
        return ResponseEntity.ok(results)
    }


    @PostMapping("/admin/session/{sessionId}/stop")
    fun stopSession(@PathVariable sessionId: Long): ResponseEntity<Map<String, String>> {
        service.stopSession(sessionId)
        return ResponseEntity.ok(mapOf("message" to "Session stopped"))
    }
}

