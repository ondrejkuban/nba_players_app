package com.ondrejkuban.monetanbaapp.data.repository

import com.ondrejkuban.monetanbaapp.domain.model.Player
import com.ondrejkuban.monetanbaapp.domain.model.PlayersPage

interface PlayersRepository {
    suspend fun getPlayers(cursor: Int? = null): PlayersPage
}