package com.example.mrm_oreo.Gadoca.Api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

object MenuFactApiClient {
    private const val BASE_URL = "https://catfact.ninja"

    val apiService: MenuFactApiClient by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MenuFactApiClient::class.java)
    }
}