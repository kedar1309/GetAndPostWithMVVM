package com.example.myapplication.data.model.repository

import com.example.myapplication.data.model.UserRequest
import com.example.myapplication.data.model.UserResponse
import com.example.myapplication.data.model.remote.ApiService
import com.example.myapplication.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class UserRepositoryImpl @Inject constructor(private val apiService: ApiService) : UserRepository {
    override fun getUserList(): Flow<List<UserResponse>> = flow {
        emit(apiService.getUserList())
    }

    override fun CreateUsers(name: String, email: String): Flow<UserResponse> = flow{
        emit(apiService.CreateUsers(UserRequest(name, email)))
    }


}