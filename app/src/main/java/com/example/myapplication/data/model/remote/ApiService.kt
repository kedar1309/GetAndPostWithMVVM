package com.example.myapplication.data.model.remote

import com.example.myapplication.data.model.UserRequest
import com.example.myapplication.data.model.UserResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface ApiService {

    @GET("users")
    fun getUserList() : List<UserResponse>

    @GET("users")
    fun CreateUsers(@Body userRequest: UserRequest): UserResponse
}