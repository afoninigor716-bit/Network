package com.example.network.domain.repository

import com.example.network.domain.model.UserInfoModel

interface AuthRepository {
    suspend fun SignIn(mail: String, password: String)

    suspend fun SignUp(userInfoModel: UserInfoModel, password: String)

    suspend fun LogOut()
}