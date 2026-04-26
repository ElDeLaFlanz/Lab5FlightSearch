package com.example.flightsearch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.remember
import com.example.flightsearch.data.local.db.AppDatabase
import com.example.flightsearch.data.repository.FlightRepository
import com.example.flightsearch.datastore.SearchDataStore
import com.example.flightsearch.ui.screen.MainScreen
import com.example.flightsearch.ui.viewmodel.FlightViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = AppDatabase.create(applicationContext)
        val repo = FlightRepository(
            db.airportDao(),
            db.favoriteDao()
        )

        val dataStore = SearchDataStore(applicationContext)

        setContent {
            val vm = remember {
                FlightViewModel(repo, dataStore) //
            }
            MainScreen(vm)
        }
    }
}

