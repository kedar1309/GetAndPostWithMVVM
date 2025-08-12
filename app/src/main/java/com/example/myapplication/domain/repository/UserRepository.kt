package com.example.myapplication.domain.repository

import com.example.myapplication.data.model.UserResponse
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    fun getUserList() : Flow<List<UserResponse>>
    fun CreateUsers(name: String, email: String): Flow<UserResponse>
}