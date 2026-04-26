package com.example.flightsearch.datastore

import android.content.Context
import androidx.datastore.preferences.core.*
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

val Context.dataStore by preferencesDataStore(name = "search")

class SearchDataStore(private val context: Context) {

    companion object {
        val LAST_QUERY = stringPreferencesKey("last_query")
    }

    val lastQuery: Flow<String> =
        context.dataStore.data.map {
            it[LAST_QUERY] ?: ""
        }

    suspend fun saveQuery(query: String) {
        context.dataStore.edit {
            it[LAST_QUERY] = query
        }
    }
}

