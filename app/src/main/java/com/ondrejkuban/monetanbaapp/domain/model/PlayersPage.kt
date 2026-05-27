package com.ondrejkuban.monetanbaapp.domain.model

data class PlayersPage(
    val players: List<Player>,
    val nextCursor: Int?
)