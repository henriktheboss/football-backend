package com.example.football.controller

import com.example.football.model.Team
import com.example.football.repository.TeamRepository
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/teams")
@CrossOrigin(origins = ["http://localhost:3000"])
class TeamController(
    private val teamRepository: TeamRepository
) {

    @GetMapping
    fun getAllTeams(): List<Team> =
        teamRepository.findAll()

    @GetMapping("/{id}")
    fun getTeamById(@PathVariable id: Long): ResponseEntity<Team> =
        teamRepository.findById(id)
            .map { ResponseEntity.ok(it) }
            .orElse(ResponseEntity.notFound().build())
}
