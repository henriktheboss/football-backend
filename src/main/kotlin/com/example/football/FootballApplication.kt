package com.example.football

import com.example.football.model.Player
import com.example.football.repository.PlayerRepository
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.context.annotation.Bean

@SpringBootApplication
class FootballApplication {

    @Bean
    fun initData(playerRepository: PlayerRepository) = org.springframework.boot.CommandLineRunner {
        if (playerRepository.count() == 0L) {
            playerRepository.saveAll(
                listOf(
                    Player(name = "Kylian Mbappé", shirtNumber = 7, position = "Forward", team = "PSG"),
                    Player(name = "Erling Haaland", shirtNumber = 9, position = "Striker", team = "Manchester City"),
                    Player(name = "Jude Bellingham", shirtNumber = 5, position = "Midfielder", team = "Real Madrid")
                )
            )
        }
    }
}

fun main(args: Array<String>) {
    runApplication<FootballApplication>(*args)
}
