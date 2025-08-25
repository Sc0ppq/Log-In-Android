package com.example.projectcompose.data

import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

object NetworkClient {
    private val json = Json {
        ignoreUnknownKeys = true // ignore fields we do not define in data class
        explicitNulls = false
    }

    private val logging = HttpLoggingInterceptor().apply {
        // logs request line and response status
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val okHttp = OkHttpClient.Builder()
        .addInterceptor(logging)
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        // build URL
        .baseUrl("https://api.open-meteo.com/")
        // executes request
        .client(okHttp)
        // passes the body to the converter
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()

    val api: OpenMeteoApi = retrofit.create(OpenMeteoApi::class.java)
}
