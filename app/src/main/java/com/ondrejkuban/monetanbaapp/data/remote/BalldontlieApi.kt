package com.ondrejkuban.monetanbaapp.data.remote

import com.ondrejkuban.monetanbaapp.data.remote.dto.PlayersResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface BalldontlieApi {
    @GET("players")
    suspend fun getPlayers(
        @Query("per_page") perPage: Int = 35,
        @Query("cursor") cursor: Int? = null
    ): PlayersResponseDto
}