package com.ext.android_apiclientlibrary

import retrofit2.http.GET

data class User(
    val id: Int,
    val name: String,
    val email: String
)

interface ApiService {

    @GET("users")
    suspend fun getUsers(): List<User>
}
