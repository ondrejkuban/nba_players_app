package com.ondrejkuban.monetanbaapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class TeamDto(
    val id: Int?,
    val conference: String?,
    val division: String?,
    val city: String?,
    val name: String?,
    @SerializedName("full_name")
    val fullName: String?,
    val abbreviation: String?
)