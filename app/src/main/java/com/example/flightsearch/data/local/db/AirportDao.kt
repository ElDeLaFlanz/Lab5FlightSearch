package com.example.flightsearch.data.local.dao

import androidx.room.*
import com.example.flightsearch.data.local.entity.AirportEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AirportDao {

    @Query("""
        SELECT * FROM airport
        WHERE iata_code LIKE '%' || :query || '%'
        OR name LIKE '%' || :query || '%'
        ORDER BY passengers DESC
    """)
    fun searchAirports(query: String): Flow<List<AirportEntity>>

    @Query("SELECT * FROM airport WHERE iata_code != :iata")
    fun getFlightsFrom(iata: String): Flow<List<AirportEntity>>
}
