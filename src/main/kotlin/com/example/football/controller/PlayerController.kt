package com.example.football.controller

import com.example.football.model.Player
import com.example.football.model.PlayerRequest
import com.example.football.repository.PlayerRepository
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@CrossOrigin(origins = ["http://localhost:3000", "http://127.0.0.1:3000"])
@RestController
@RequestMapping("/players")
class PlayerController(
    private val playerRepository: PlayerRepository
) {

    @GetMapping
    fun getPlayers(@RequestParam(required = false) team: String?): List<Player> {
        return if (team.isNullOrBlank()) {
            playerRepository.findAll()
        } else {
            playerRepository.findByTeamIgnoreCase(team)
        }
    }

    @GetMapping("/{id}")
    fun getPlayerById(@PathVariable id: Long): Player =
        playerRepository.findById(id)
            .orElseThrow { NoSuchElementException("Player with id $id not found") }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createPlayer(@RequestBody request: PlayerRequest): Player {
        val player = Player(
            name = request.name,
            shirtNumber = request.shirtNumber,
            position = request.position,
            team = request.team
        )
        return playerRepository.save(player)
    }
}
