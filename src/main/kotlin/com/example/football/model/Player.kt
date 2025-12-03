package com.example.football.model

import jakarta.persistence.*

@Entity
@Table(name = "player")
class Player(

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    var id: Long? = null,

    @Column(nullable = false)
    var name: String = "",

    @Column(nullable = false, name = "shirt_number")
    var shirtNumber: Int = 0,

    @Column(nullable = false)
    var position: String = "",

    @Column(nullable = false)
    var team: String = ""
) {
    constructor() : this(null, "", 0, "", "")
}
