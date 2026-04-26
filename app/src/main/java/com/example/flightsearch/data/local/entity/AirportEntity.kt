package com.example.flightsearch.data.local.entity

import androidx.room.*

@Entity(tableName = "airport")
data class AirportEntity(
    @PrimaryKey val id: Int,
    @ColumnInfo(name = "iata_code") val iataCode: String,
    val name: String,
    val passengers: Int
)
