package com.example.flightsearch.data.repository

import com.example.flightsearch.data.local.dao.*
import com.example.flightsearch.data.local.entity.*

class FlightRepository(
    private val airportDao: AirportDao,
    private val favoriteDao: FavoriteDao
) {

    fun searchAirports(query: String) =
        airportDao.searchAirports(query)

    fun getFlights(from: String) =
        airportDao.getFlightsFrom(from)

    fun getFavorites() =
        favoriteDao.getFavorites()

    suspend fun toggleFavorite(dep: String, dest: String) {
        val isFav = favoriteDao.isFavorite(dep, dest)

        if (isFav) {
            favoriteDao.delete(dep, dest)
        } else {
            favoriteDao.insert(
                FavoriteEntity(
                    departureCode = dep,
                    destinationCode = dest
                )
            )
        }
    }
}

