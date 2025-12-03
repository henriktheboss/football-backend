package com.example.football.model

data class PlayerRequest(
    val name: String,
    val shirtNumber: Int,
    val position: String,
    val team: String
)