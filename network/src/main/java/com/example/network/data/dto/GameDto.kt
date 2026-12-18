package com.example.network.data.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
internal data class GameDto(
    @SerialName("id")
    val id: String? = null,

    @SerialName("title")
    val title: String = "",

    @SerialName("game_category")
    val gameCategory: String = "",

    @SerialName("winning_price")
    val winningPrice: Int = 0,

    @SerialName("description")
    val description: String = "",

    @SerialName("status")
    val status: String = "waiting",

    @SerialName("creator_id")
    val creatorId: String? = null,

    @SerialName("creator_name")
    val creatorName: String = "",

    @SerialName("opponent_id")
    val opponentId: String? = null,

    @SerialName("opponent_name")
    val opponentName: String = "",

    @SerialName("winner_id")
    val winnerId: String? = null
)