package com.ondrejkuban.monetanbaapp.data.remote.dto

import com.google.gson.annotations.SerializedName

data class MetaDto (
    @SerializedName("next_curson")
    val nextCursor : Int?,
    @SerializedName("per_page")
    val perPage : Int?
)