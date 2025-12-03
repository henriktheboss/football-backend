package com.example.football

import com.example.football.model.Player
import com.example.football.model.Team
import com.example.football.repository.TeamRepository
import org.springframework.boot.CommandLineRunner
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class FootballApplication {

    @Bean
    fun initData(teamRepository: TeamRepository) = CommandLineRunner {
        if (teamRepository.count() == 0L) {
            val team = Team(
                name = "FC Barcelona",
                city = "Barcelona"
            )

            team.addPlayer(Player(name = "Marc-André ter Stegen", position = "Goalkeeper", shirtNumber = 1))
            team.addPlayer(Player(name = "Alejandro Balde", position = "Left Back", shirtNumber = 3))
            team.addPlayer(Player(name = "Ronald Araújo", position = "Centre Back", shirtNumber = 4))
            team.addPlayer(Player(name = "Jules Koundé", position = "Centre Back", shirtNumber = 23))
            team.addPlayer(Player(name = "João Cancelo", position = "Right Back", shirtNumber = 2))

            team.addPlayer(Player(name = "Frenkie de Jong", position = "Midfielder", shirtNumber = 21))
            team.addPlayer(Player(name = "Pedri", position = "Midfielder", shirtNumber = 8))
            team.addPlayer(Player(name = "Gavi", position = "Midfielder", shirtNumber = 6))

            team.addPlayer(Player(name = "Raphinha", position = "Right Wing", shirtNumber = 11))
            team.addPlayer(Player(name = "Lewandowski", position = "Striker", shirtNumber = 9))
            team.addPlayer(Player(name = "Lamine Yamal", position = "Left Wing", shirtNumber = 27))

            teamRepository.save(team)
        }
    }
}

fun main(args: Array<String>) {
    runApplication<FootballApplication>(*args)
}
