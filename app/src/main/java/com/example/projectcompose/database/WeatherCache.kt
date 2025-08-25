package com.example.projectcompose.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "weather_cache")
data class WeatherCache(
    @PrimaryKey val id: Int = 1, // one city
    val updatedAt: Long, // epoch millis
    val payload: String  // the json
)

