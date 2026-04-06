package ru.job4j.entity

import kotlinx.serialization.Serializable

@Serializable
data class Contract(
    val id: String,
    val clientId: String
)