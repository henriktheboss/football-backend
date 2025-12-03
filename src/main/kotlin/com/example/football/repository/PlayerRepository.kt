package com.example.football.repository

import com.example.football.model.Player
import org.springframework.data.jpa.repository.JpaRepository

interface PlayerRepository : JpaRepository<Player, Long> {
    fun findByTeamIgnoreCase(team: String): List<Player>
}
