package com.example.myapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.myapplication.data.model.UserResponse
import com.example.myapplication.domain.repository.usecase.UserUsecase
import dagger.hilt.android.internal.lifecycle.HiltViewModelMap
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewmodel @Inject constructor(private val userUsecase: UserUsecase)  : ViewModel(){

    var _listUsers: MutableStateFlow<List<UserResponse>> = MutableStateFlow(emptyList())
    var list : StateFlow<List<UserResponse>> = _listUsers

    var _uiState  =  MutableStateFlow<UIState<List<UserResponse>>>(UIState.Loading)
    var uistate : StateFlow<UIState<List<UserResponse>>> =  _uiState

    fun getUserList(){

       viewModelScope.launch {
           _uiState.value = UIState.Loading
           try{
               userUsecase.invokeUserList().collect{ list ->
                   _listUsers.value = list
               }
               _uiState.value = UIState.Success(list)
           }catch (e: Exception){
              _uiState.value = UIState.Fail("${e.message}")
           }

       }

    }

    fun createUser( name: String , email: String  ){
        viewModelScope.launch {
            userUsecase.invokeCreateUser(name, email)
        }

    }
}