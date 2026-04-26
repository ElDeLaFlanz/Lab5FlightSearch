package com.example.flightsearch.ui.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.flightsearch.ui.viewmodel.FlightViewModel

@Composable
fun MainScreen(viewModel: FlightViewModel) {

    val query by viewModel.query.collectAsState()
    val airports by viewModel.airports.collectAsState()
    val selectedAirport by viewModel.selectedAirport.collectAsState()
    val flights by viewModel.flights.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        TextField(
            value = query,
            onValueChange = { viewModel.updateQuery(it) },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("Enter airport") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        // ЕСЛИ ПУСТО то ПОКАЗЫВАЕМ ИЗБРАННОЕ
        if (query.isEmpty()) {

            Text("Favorite routes", style = MaterialTheme.typography.titleLarge)

            LazyColumn {
                items(favorites) { fav ->

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Column {
                                Text("DEPART: ${fav.departureCode}")
                                Text("ARRIVE: ${fav.destinationCode}")
                            }

                            IconButton(
                                onClick = {
                                    viewModel.toggleFavorite(
                                        fav.departureCode,
                                        fav.destinationCode
                                    )
                                }
                            ) {
                                Icon(Icons.Filled.Star, contentDescription = "fav")
                            }
                        }
                    }
                }
            }
        }

        // СПИСОК АЭРОПОРТОВ
        else if (selectedAirport == null) {

            LazyColumn {
                items(airports) { airport ->
                    Text(
                        text = "${airport.iataCode} - ${airport.name}",
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                viewModel.selectAirport(airport.iataCode)
                            }
                            .padding(16.dp)
                    )
                }
            }
        }

        // РЕЙСЫ
        else {

            Text(
                "Flights from $selectedAirport",
                style = MaterialTheme.typography.titleLarge
            )

            LazyColumn {
                items(flights) { airport ->

                    val isFavorite = favorites.any {
                        it.departureCode == selectedAirport &&
                                it.destinationCode == airport.iataCode
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {

                            Column {
                                Text("DEPART: $selectedAirport")
                                Text("ARRIVE: ${airport.iataCode}")
                                Text(airport.name)
                            }

                            IconButton(
                                onClick = {
                                    viewModel.toggleFavorite(
                                        selectedAirport!!,
                                        airport.iataCode
                                    )
                                }
                            ) {
                                Icon(
                                    imageVector = if (isFavorite)
                                        Icons.Filled.Star
                                    else
                                        Icons.Outlined.StarBorder,
                                    contentDescription = "fav"
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

