package com.example.mrm_oreo.Gadoca.Api

import com.example.mrm_oreo.Gadoca.Model.MenuFactModel
import retrofit2.http.GET

interface MenuFactApiService {
    @GET("fact")
    suspend fun getCatFact(): MenuFactModel
}
