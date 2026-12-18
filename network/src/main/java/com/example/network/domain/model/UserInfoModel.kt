package com.example.network.domain.model

data class UserInfoModel(
    val id: String = "",
    val fullName: String,
    val userName: String,
    val mail: String,
    val phone: String
)