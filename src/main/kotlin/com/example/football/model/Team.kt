package com.example.football.model

import com.fasterxml.jackson.annotation.JsonManagedReference
import jakarta.persistence.CascadeType
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.OneToMany
import jakarta.persistence.Table

@Entity
@Table(name = "teams")
class Team(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    var name: String = "",

    var city: String = "",

    @OneToMany(
        mappedBy = "team",
        cascade = [CascadeType.ALL],
        orphanRemoval = true,
        fetch = FetchType.LAZY
    )
    @JsonManagedReference
    var players: MutableList<Player> = mutableListOf()
) {
    fun addPlayer(player: Player) {
        players.add(player)
        player.team = this
    }

    fun removePlayer(player: Player) {
        players.remove(player)
        player.team = null
    }
}