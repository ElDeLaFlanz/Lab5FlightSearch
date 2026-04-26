package com.example.flightsearch.data.local.db

import android.content.Context
import androidx.room.*
import com.example.flightsearch.data.local.dao.*
import com.example.flightsearch.data.local.entity.*

@Database(
    entities = [AirportEntity::class, FavoriteEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun airportDao(): AirportDao
    abstract fun favoriteDao(): FavoriteDao

    companion object {

        fun create(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context,
                AppDatabase::class.java,
                "flight_search.db"
            )
                .createFromAsset("flight_search.db")
                .build()
        }
    }
}

