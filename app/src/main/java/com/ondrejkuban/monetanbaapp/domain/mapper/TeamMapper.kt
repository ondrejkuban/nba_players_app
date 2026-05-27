package com.ondrejkuban.monetanbaapp.domain.mapper

import com.ondrejkuban.monetanbaapp.data.remote.dto.TeamDto
import com.ondrejkuban.monetanbaapp.domain.model.Team

fun TeamDto.toDomainOrNull(): Team? {
    val safeId = id ?: return null
    return Team(
        id = safeId,
        abbreviation = abbreviation.orEmpty(),
        city = city.orEmpty(),
        conference = conference.orEmpty(),
        division = division.orEmpty(),
        fullName = fullName.orEmpty(),
        name = name.orEmpty()
    )
}