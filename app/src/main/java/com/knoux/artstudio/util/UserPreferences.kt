package com.knoux.artstudio.util

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class UserPreferences(private val context: Context) {

    companion object {
        val SECURE_MODE = booleanPreferencesKey("secure_mode")
        val THEME_MODE = stringPreferencesKey("theme_mode")
    }

    suspend fun isSecureModeEnabled(): Boolean {
        return context.dataStore.data.map { it[SECURE_MODE] ?: false }.first()
    }

    suspend fun setSecureMode(enabled: Boolean) {
        context.dataStore.edit { it[SECURE_MODE] = enabled }
    }

    val themeMode: Flow<String> = context.dataStore.data.map { 
        it[THEME_MODE] ?: "dark"
    }
}
