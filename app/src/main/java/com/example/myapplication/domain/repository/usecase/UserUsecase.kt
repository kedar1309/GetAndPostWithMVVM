package com.example.myapplication.domain.repository.usecase

import com.example.myapplication.domain.repository.UserRepository
import javax.inject.Inject

class UserUsecase @Inject  constructor(private val repository: UserRepository){

    suspend fun  invokeUserList()= repository.getUserList()

    suspend fun invokeCreateUser(name: String , email : String) = repository.CreateUsers(name, email)
}