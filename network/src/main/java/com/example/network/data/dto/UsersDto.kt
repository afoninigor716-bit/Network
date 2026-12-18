package com.example.network.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class UsersDto(
    @SerialName("id")
    val id: String? = null,

    @SerialName("fullname")
    val fullName: String = "",

    @SerialName("username")
    val userName: String = "",

    @SerialName("mail")
    val mail: String = "",

    @SerialName("phone")
    val phone: String = "",

    @SerialName("status")
    val status: String = "online",

    @SerialName("earned")
    val earned: Int = 0,

    @SerialName("staked")
    val staked: Int = 0,

    @SerialName("rank")
    val rank: String = "Bronze Player",

)