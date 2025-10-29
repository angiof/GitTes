package com.example.gittes.data.repository

import com.example.gittes.data.model.Repository
import com.example.gittes.data.model.User
import com.example.gittes.data.remote.RetrofitInstance

class GitHubRepository {

    private val api = RetrofitInstance.api

    suspend fun searchRepositories(query: String): Result<List<Repository>> {
        return try {
            val response = api.searchRepositories(query)
            Result.success(response.items)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getWatchers(owner: String, repo: String): Result<List<User>> {
        return try {
            val watchers = api.getWatchers(owner, repo)
            Result.success(watchers)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
