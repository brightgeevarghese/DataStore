package com.example.dsdemo.screens.login

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.dsdemo.data.local.PreferenceUtil

@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val viewModel: LoginViewModel = viewModel(
        factory = viewModelFactory {
            initializer{
                LoginViewModel(PreferenceUtil(context))
            }
        }
    )
    val uiState: LoginUiState by viewModel.uiState.collectAsState()

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = "Login Screen")
        OutlinedTextField(
            value = uiState.username,
            onValueChange = { username -> viewModel.onUsernameChange(username) },
            label = { Text("Username") }
        )
        OutlinedTextField(
            value = uiState.password,
            onValueChange = { password -> viewModel.onPasswordChange(password) },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )
        Row(
            modifier = modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { viewModel.onClear() },
                modifier = Modifier.weight(2f),
                shape = RoundedCornerShape(25)
            ) {
                Text(text = "Clear")
            }
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = { viewModel.onLogin() },
                modifier = Modifier.weight(2f),
                shape = RoundedCornerShape(25)
            ) {
                Text(text = "Login")
            }
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}