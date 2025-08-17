package com.example.dsdemo.screens.login

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.dsdemo.data.local.PreferenceUtil
import com.example.dsdemo.data.local.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LoginViewModel(
    private val preferenceUtil: PreferenceUtil
): ViewModel() {
    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    init {
        // Auto login check
        viewModelScope.launch {
            val user = preferenceUtil.getUser().first()
            if (user != null) {
                if (user.username == "admin" && user.password == "admin") {
                    _uiState.update { it.copy(loginSuccess = true) }
                    //navigate to welcome screen
                    Log.d("LoginViewModel", "Auto login successful")
                }
            }
        }
    }

    fun onUsernameChange(username: String) {
        _uiState.update { it.copy(username = username) }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password) }
    }

    fun onLogin() {
        viewModelScope.launch {
            if (uiState.value.username == "admin" && uiState.value.password == "admin") {
                preferenceUtil.saveUser(User(uiState.value.username, uiState.value.password))
                _uiState.update { it.copy(loginSuccess = true) }
                //navigate to welcome screen
                Log.d("LoginViewModel", "Login successful")
            } else {
                _uiState.update { it.copy(error = "Invalid username or password") }
            }
        }
    }

    fun onClear() {
        _uiState.update { it.copy(username = "", password = "") }
    }
}