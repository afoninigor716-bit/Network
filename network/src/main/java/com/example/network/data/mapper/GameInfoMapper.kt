package com.example.network.data.mapper

import com.example.network.data.dto.GameDto
import com.example.network.domain.model.GameModel

internal fun GameDto.toDomain(): GameModel = GameModel(
    id = id ?: "",
    title = title,
    gameCategory = gameCategory,
    winningPrice = winningPrice,
    description = description,
    status = status,
    opponentId = opponentId ?: "",
    opponentName = opponentName,
    creatorId = creatorId?: "",
    creatorName = creatorName,
    winnerId = winnerId ?: ""
)

internal fun GameModel.toData(): GameDto = GameDto(
    id = id.ifEmpty { null },
    title = title,
    gameCategory = gameCategory,
    winningPrice = winningPrice,
    description = description,
    status = status,
    creatorId = creatorId,
    creatorName = creatorName,
    opponentId = opponentId.ifEmpty { null },
    opponentName = opponentName,
    winnerId = winnerId.ifEmpty { null }
)