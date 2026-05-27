package com.ondrejkuban.monetanbaapp.domain.mapper

import com.ondrejkuban.monetanbaapp.data.remote.dto.PlayerDto
import com.ondrejkuban.monetanbaapp.data.remote.dto.PlayersResponseDto
import com.ondrejkuban.monetanbaapp.domain.model.Player
import com.ondrejkuban.monetanbaapp.domain.model.PlayersPage

fun PlayerDto.toDomainOrNull() : Player? {
    val safeId = id ?: return null
    val safeFirstName = firstName ?: return null
    val safeLastName = lastName ?: return null
    return Player(
        id = safeId,
        firstName = safeFirstName,
        lastName = safeLastName,
        position = position,
        heightInInches = heightInInches,
        weightInPounds = weightInPounds,
        jerseyNumber = jerseyNumber,
        college = college,
        country = country,
        draftYear = draftYear,
        draftRound = draftRound,
        draftNumber = draftNumber,
        team = team?.toDomainOrNull()
    )
}

fun PlayersResponseDto.toDomain(): PlayersPage {
    return PlayersPage(
        players = data.orEmpty().mapNotNull{ playerDto -> playerDto.toDomainOrNull()},
        nextCursor = meta?.nextCursor
    )
}

