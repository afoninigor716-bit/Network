package com.example.network.data.repository

import android.util.Log
import com.example.network.data.dto.UsersDto
import com.example.network.data.mapper.toProfileModel
import com.example.network.data.network.SupaBase
import com.example.network.domain.model.ProfileInfoModel
import com.example.network.domain.repository.ProfileRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from

class ProfileRepositoryImpl : ProfileRepository{
    private val supabase = SupaBase.supabase

    override suspend fun GetInfoProfile() : ProfileInfoModel{
        return try{
            supabase.auth.awaitInitialization()
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw IllegalStateException("Пользователь не авторизован")

            val dto = supabase.from("Users")
                .select {
                    filter { eq("id", userId) }
                }
                .decodeSingle<UsersDto>()

            Log.i("Profile", "[Profile]: Успешное получение информации профиля")
            dto.toProfileModel()
        }catch (e: Exception){
            Log.e("Profile", "[Profile]: Ошибка - ${e.message}")
            throw Exception(e.message?: "Ошибка")
        }
    }

    override suspend fun EditProfile(newUserName: String) {
        try {
            supabase.auth.awaitInitialization()
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw IllegalStateException("Пользователь не авторизован")

            supabase.from("Users").update(
                { set("username", newUserName) }
            ) {
                filter { eq("id", userId) }
            }
            Log.i("Profile", "[Profile]: Имя профиля успешно обновлено")
        } catch (e: Exception) {
            Log.e("Profile", "[Profile]: Ошибка обновления профиля - ${e.message}")
            throw Exception(e.message ?: "Ошибка обновления профиля")
        }
    }






}