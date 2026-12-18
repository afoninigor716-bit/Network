package com.example.network.domain.repository

import com.example.network.domain.model.ProfileInfoModel
import com.example.network.domain.model.UserInfoModel

interface ProfileRepository {
    suspend fun GetInfoProfile(): ProfileInfoModel

    suspend fun EditProfile(newUserName: String)

//    suspend fun GetAllProfile():List<UserInfoModel>
}