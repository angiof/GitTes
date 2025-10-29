package com.example.gittes.data.remote

import com.example.gittes.data.model.SearchResponse
import com.example.gittes.data.model.User
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface GitHubApiService {

    @GET("search/repositories")
    suspend fun searchRepositories(
        @Query("q") query: String,
        @Query("per_page") perPage: Int = 30
    ): SearchResponse

    @GET("repos/{owner}/{repo}/subscribers")
    suspend fun getWatchers(
        @Path("owner") owner: String,
        @Path("repo") repo: String,
        @Query("per_page") perPage: Int = 30
    ): List<User>
}
