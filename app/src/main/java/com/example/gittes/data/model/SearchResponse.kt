package com.example.gittes.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SearchResponse(
    @SerialName("total_count")
    val totalCount: Int,
    val items: List<Repository>
)
