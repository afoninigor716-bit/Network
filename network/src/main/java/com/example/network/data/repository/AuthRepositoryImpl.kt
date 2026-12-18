package com.example.network.data.repository

import com.example.network.domain.model.UserInfoModel
import android.util.Log
import com.example.network.data.mapper.toData
import com.example.network.data.network.SupaBase
import com.example.network.domain.repository.AuthRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.auth.providers.builtin.Email
import io.github.jan.supabase.postgrest.from

class AuthRepositoryImpl : AuthRepository{
    private val supabase = SupaBase.supabase

    override suspend fun SignUp(userInfoModel: UserInfoModel, password: String){
        try{
            val result = supabase.auth.signUpWith(Email){
                email = userInfoModel.mail
                this.password = password
            }

            val currentId = result?.id ?: SupaBase.supabase.auth.currentUserOrNull()?.id?:""

            val userDto = userInfoModel.copy(id = currentId).toData()

            supabase.from("Users").insert(userDto)

            Log.i("AuthRepository", "[AuthRepository]: Регистрация - Создан пользователь ${userInfoModel.userName}")


        }catch(e:Exception){
            Log.e("AuthRepository", "[AuthRepository]: Ошибка регистарции - ${e.message}")
            throw Exception(e.message ?: "Ошибка регистрации")
        }
    }

    override suspend fun SignIn(mail: String, password: String){
        try{
            supabase.auth.signInWith(Email){
                email = mail
                this.password = password
            }

            Log.i("AuthRepository", "[AuthRepository]: Вход - Успешная авторизация")
        }catch (e: Exception){
            Log.e("AuthRepository", "[AuthRepository]: Ошибка входа - ${e.message}")
            throw Exception(e.message?:"Неверная почта или пароль")
        }
    }

    override suspend fun LogOut(){
        try {
            supabase.auth.signOut()
            Log.i("AuthRepository", "[AuthRepository]: Выход")
        } catch (e: Exception) {
            Log.e("AuthRepository", "[AuthRepository]: Ошибка выхода — ${e.message}")
            throw Exception(e.message ?: "Ошибка выхода из аккаунта")
        }
    }

}

