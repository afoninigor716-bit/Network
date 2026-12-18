package com.example.network.domain.model

data class ProfileInfoModel(
    val id: String = "",
    val userName: String,
    val status: String,
    val earned: Int,
    val staked: Int,
    val rank: String
)