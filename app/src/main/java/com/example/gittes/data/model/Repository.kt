package com.example.gittes.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Repository(
    val id: Long,
    val name: String,
    @SerialName("full_name")
    val fullName: String,
    val owner: Owner,
    val description: String? = null,
    @SerialName("html_url")
    val htmlUrl: String,
    @SerialName("watchers_count")
    val watchersCount: Int = 0
)

@Serializable
data class Owner(
    val login: String,
    val id: Long,
    @SerialName("avatar_url")
    val avatarUrl: String
)
