package com.example.projectcompose.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface WeatherDao {
    @Query("SELECT * FROM weather_cache WHERE id = 1")
    fun observe(): Flow<WeatherCache?>

    @Query("SELECT * FROM weather_cache WHERE id = 1")
    suspend fun getOnce(): WeatherCache?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(cache: WeatherCache)
}
