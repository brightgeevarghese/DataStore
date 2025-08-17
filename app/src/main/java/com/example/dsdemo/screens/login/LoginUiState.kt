package com.example.dsdemo.screens.login

data class LoginUiState(
    val username: String = "",
    val password: String = "",
    val error: String = "",
    val isLoading: Boolean = false,
    val loginSuccess: Boolean = false,
)
