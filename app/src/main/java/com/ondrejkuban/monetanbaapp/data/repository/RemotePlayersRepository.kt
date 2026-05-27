package com.ondrejkuban.monetanbaapp.data.repository

import com.ondrejkuban.monetanbaapp.data.remote.BalldontlieApi
import com.ondrejkuban.monetanbaapp.domain.mapper.toDomain
import com.ondrejkuban.monetanbaapp.domain.model.PlayersPage

class RemotePlayersRepository(
    private val api: BalldontlieApi
) : PlayersRepository {
    override suspend fun getPlayers(cursor: Int?): PlayersPage {
        return api.getPlayers(perPage = 35,cursor = cursor).toDomain()
    }
}