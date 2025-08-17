package com.example.dsdemo.data.local

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.dsdemo.data.local.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map

class PreferenceUtil(val context: Context) {
    companion object {
        private val Context.dataStore by preferencesDataStore("user_preferences")
    }

    suspend fun saveUser(user: User) {
        context.dataStore.edit { preferences ->
            preferences[stringPreferencesKey("USERNAME")] = user.username
            preferences[stringPreferencesKey("PASSWORD")] = user.password
        }
    }
    fun getUser(): Flow<User?> {
        return context.dataStore.data.map { preferences ->
            val username: String? = preferences[stringPreferencesKey("USERNAME")]
            val password: String? = preferences[stringPreferencesKey("PASSWORD")]
            if (username != null && password != null) {
                User(username, password)
            } else {
                null
            }
        }.distinctUntilChanged()
    }
}