package com.ondrejkuban.monetanbaapp.domain.model

data class Player(
    val id : Int,
    val firstName : String,
    val lastName : String,
    val position : String?,
    val heightInInches : String?,
    val weightInPounds : Int?,
    val jerseyNumber : Int?,
    val college : String?,
    val country : String?,
    val draftYear : Int?,
    val draftRound : Int?,
    val draftNumber : Int?,
    val team : Team?
){
    fun getFullName() = "$firstName $lastName"
}