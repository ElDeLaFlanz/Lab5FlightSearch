package com.example.flightsearch.data.local.dao

import androidx.room.*
import com.example.flightsearch.data.local.entity.FavoriteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorite")
    fun getFavorites(): Flow<List<FavoriteEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fav: FavoriteEntity)

    @Query("""
        DELETE FROM favorite 
        WHERE departure_code = :dep AND destination_code = :dest
    """)
    suspend fun delete(dep: String, dest: String)

    @Query("""
        SELECT EXISTS(
            SELECT 1 FROM favorite 
            WHERE departure_code = :dep AND destination_code = :dest
        )
    """)
    suspend fun isFavorite(dep: String, dest: String): Boolean
}
