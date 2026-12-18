package com.example.network.data.repository

import android.util.Log
import com.example.network.data.dto.GameDto
import com.example.network.data.dto.UsersDto
import com.example.network.data.mapper.toData
import com.example.network.data.mapper.toDomain
import com.example.network.data.mapper.toProfileModel
import com.example.network.data.network.SupaBase
import com.example.network.domain.model.GameModel
import com.example.network.domain.repository.GameRepository
import io.github.jan.supabase.auth.auth
import io.github.jan.supabase.postgrest.from
import kotlinx.coroutines.selects.select

class GameRepositoryImpl : GameRepository{
    private val supabase = SupaBase.supabase
    private val tag = "GameRepositoryImpl"

    override suspend fun CreateGame(gameModule: GameModel){
        try{
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw IllegalStateException("Пользователь не авторизован")

            val creator = supabase.from("Users")
                .select {
                    filter {
                        eq("id", userId)
                    }
                }
                .decodeSingle<UsersDto>()

            val gameDto = gameModule.copy(
                creatorId = userId,
                creatorName = creator.userName
            ).toData()

            supabase.from("Games").insert(gameDto)

            Log.i(tag, "Игра создаан- ${gameModule.title}")
        }catch (e: Exception){
            Log.e(tag, "ОШибка создания игры - ${e.message}")
            throw Exception(e.message?:"Ошибка создания игры")
        }
    }

    override suspend fun ListGame(): List<GameModel>{
        return try{
            val dto = supabase.from("Games").select().decodeList<GameDto>()
            Log.i(tag, "Список игр получен")
            dto.map{it.toDomain()}
        }catch (e: Exception){
            Log.e(tag, "Ошибка - ${e.message}")
            throw Exception(e.message?: "Ошибка")
        }
    }

    override suspend fun GetInfoGame(id: String): GameModel{
        return try{
            val dto = supabase.from("Games").select { filter { eq("id", id) } }.decodeSingle<GameDto>()
            Log.i(tag, "Получена информация об игре")
            dto.toDomain()
        }catch (e: Exception){
            Log.e(tag, "Ошибка - ${e.message}")
            throw Exception(e.message?: "Ошибка")
        }
    }

    override suspend fun ConnectionGame(id: String, opponentName: String) {
        try{
            val userId = supabase.auth.currentUserOrNull()?.id
                ?: throw IllegalStateException("Пользователь не авторизован")

            supabase.from("Games")
                .update({
                    set("opponent_id", userId)
                    set("opponent_name", opponentName)
                    set("status", "active")
                })
                {filter {
                    eq("id", id)
                }}
            Log.i(tag, "Подключено к игре")
        }catch (e: Exception){
            Log.e(tag, "Ошибка - ${e.message}")
            throw Exception(e.message?: "Ошибка подключения к игре")
        }

    }

    override suspend fun SaveGame(id: String, winnerId: String, winningPrise: Int, earned: Int){
        try{
            supabase.from("Games")
                .update(
                    {
                    set("status", "completed")
                    set("winner_id", winnerId)
                    }
                ){
                    filter {
                        eq("id", id)
                    }
                }

            supabase.from("Users")
                .update(
                    {
                    set("earned", earned + winningPrise)
                    }
                ){
                    filter {
                        eq("id", winnerId)
                    }
                }

            Log.i(tag, "Игра сохранена")
        }catch (e: Exception){
            Log.e(tag, "Ошибка - ${e.message}")
            throw Exception(e.message?: "Ошибка сохранения")
        }

    }
}