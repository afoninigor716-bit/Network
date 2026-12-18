package com.example.network.data.mapper

import com.example.network.data.dto.UsersDto
import com.example.network.domain.model.ProfileInfoModel
import com.example.network.domain.model.UserInfoModel

internal fun UsersDto.toDomain(): UserInfoModel = UserInfoModel(
    id = id?: "",
    fullName = fullName,
    userName = userName,
    mail = mail,
    phone = phone
)

internal fun UsersDto.toProfileModel(): ProfileInfoModel = ProfileInfoModel(
    id = id?: "",
    userName = userName,
    status = status,
    earned = earned,
    staked = staked,
    rank = rank
)

internal fun UserInfoModel.toData(): UsersDto = UsersDto(
    id = id.ifEmpty { null },
    fullName = fullName,
    userName = userName,
    mail = mail,
    phone = phone
)