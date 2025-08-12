package com.example.myapplication.presentation

sealed class UIState<out T>{
    object  IDEL : UIState<Nothing>()
    object Loading: UIState<Nothing>()
    data class Success<T>(val data : T?) : UIState<T>()
    data class Fail<T>(val message :String) : UIState<T>()
}