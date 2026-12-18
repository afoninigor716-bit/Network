package com.example.network.domain.repository

import com.example.network.domain.model.GameModel

interface GameRepository {
    suspend fun CreateGame(game: GameModel)

    suspend fun ListGame(): List<GameModel>

    suspend fun GetInfoGame(id: String): GameModel

    suspend fun ConnectionGame(id: String, opponentName: String)

    suspend fun SaveGame(id: String, winnerId: String, winningPrise: Int, earned: Int)
}