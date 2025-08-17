package com.example.dsdemo

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import com.example.dsdemo.data.local.PreferenceUtil
import com.example.dsdemo.data.local.User
import com.example.dsdemo.screens.login.LoginScreen
import com.example.dsdemo.ui.theme.DsDemoTheme
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DsDemoTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LoginScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

//// At the top level of your kotlin file:
//val Context.dataStore:
//        DataStore<Preferences> by preferencesDataStore(name = "user_preferences")
@Composable
fun LoginScreen2(
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val preferenceUtil = PreferenceUtil(context)

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
//        verticalArrangement = Arrangement.Center
    ) {
        var username by rememberSaveable { mutableStateOf("") }
        var password by rememberSaveable { mutableStateOf("") }

        LaunchedEffect(Unit) {
            CoroutineScope(Dispatchers.IO).launch {
                if (preferenceUtil.getUser().first() != null) {
                        val user = preferenceUtil.getUser().first()
                        if (user != null) {
                            if (user.username == "admin" && user.password == "admin") {
                                Log.d("LoginScreen", "Login Pref successful")
                            } else {
                                Log.d("LoginScreen", "Login Pref failed")
                            }
                        }
                }
            }
        }

        Text(text = "Login Screen")
        OutlinedTextField(
            value = username,
            onValueChange = { username = it },
            label = { Text("Username") }
        )
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )
        Row(
            modifier = modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = { /*TODO*/ },
                modifier = Modifier.weight(2f),
                shape = RoundedCornerShape(25)
            ) {
                Text(text = "Clear")
            }
            Spacer(modifier = Modifier.weight(1f))

            Button(
                onClick = {
                    CoroutineScope(Dispatchers.IO).launch {
                        if (username == "admin" && password == "admin") {
                            if (preferenceUtil.getUser().first() == null) {
                                preferenceUtil.saveUser(User(username, password))
                                Log.d("LoginScreen", "Login successful")
                            }
                        } else {
                            Log.d("LoginScreen", "Login failed")
                        }
                    }
                },
                modifier = Modifier.weight(2f),
                shape = RoundedCornerShape(25)
            ) {
                Text(text = "Login")
            }
            Spacer(modifier = Modifier.weight(1f))
        }
    }
}


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    DsDemoTheme {
        Greeting("Android")
    }
}