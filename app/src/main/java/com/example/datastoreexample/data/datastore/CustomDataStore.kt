package com.example.datastoreexample.data.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// At the top level of your kotlin file:
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class CustomDataStore(private val context: Context) { // Pass context in the constructor


    //  Use the context provided by the constructor to access dataStore
    //  Read from DataStore
    fun counterFlow(): Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[EXAMPLE_COUNTER_KEY] ?: 0
    }

    //  Write to DataStore
    suspend fun incrementCounter() {
        context.dataStore.edit { settings ->
            val currentCounterValue = settings[EXAMPLE_COUNTER_KEY] ?: 0
            settings[EXAMPLE_COUNTER_KEY] = currentCounterValue + 1
        }
    }

    suspend fun saveName(name: String) {
        context.dataStore.edit { preferences ->
            preferences[NAME_KEY] = name
        }
    }

    fun readName(): Flow<String> {
        return context.dataStore.data.map { preferences ->
            // Si no hay ningún valor, devuelve un string vacío.
            preferences[NAME_KEY] ?: ""
        }
    }

    companion object {
        val EXAMPLE_COUNTER_KEY = intPreferencesKey("example_counter")
        val NAME_KEY = stringPreferencesKey("user_name")
    }
}
