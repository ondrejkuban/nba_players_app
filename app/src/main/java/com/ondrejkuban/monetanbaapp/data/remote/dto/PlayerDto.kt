package com.ondrejkuban.monetanbaapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class PlayerDto(
    val id: Int?,
    @SerializedName("first_name")
    val firstName: String?,
    @SerializedName("last_name")
    val lastName: String?,
    val position: String?,
    @SerializedName("height")
    val heightInInches: String?,
    @SerializedName("weight")
    val weightInPounds: Int?,
    @SerializedName("jersey_number")
    val jerseyNumber: Int?,
    val college: String?,
    val country: String?,
    @SerializedName("draft_year")
    val draftYear: Int?,
    @SerializedName("draft_round")
    val draftRound: Int?,
    @SerializedName("draft_number")
    val draftNumber: Int?,
    val team: TeamDto?
)
