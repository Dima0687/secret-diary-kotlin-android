package de.eisner.secretdiary.model

import java.util.UUID

data class DiaryEntry(
    val id: String = UUID.randomUUID().toString(),
    val timestamp: String,
    val content: String
)
