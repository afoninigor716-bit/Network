package com.example.network.domain.model

import android.icu.text.CaseMap

data class GameModel(
    val id: String = "",
    val title: String,
    val gameCategory: String,
    val winningPrice: Int,
    val description: String,
    val status: String = "waiting",
    val opponentId: String = "",
    val opponentName: String = "",
    val creatorId: String = "",
    val creatorName: String,
    val winnerId: String = ""
)