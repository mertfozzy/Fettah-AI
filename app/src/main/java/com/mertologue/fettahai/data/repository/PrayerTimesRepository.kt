package com.mertologue.fettahai.data.repository

import com.mertologue.fettahai.data.api.AladhanApiService
import com.mertologue.fettahai.data.model.PrayerResponse
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class PrayerTimesRepository {
    private val retrofit = Retrofit.Builder()
        .baseUrl("https://api.aladhan.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    private val api = retrofit.create(AladhanApiService::class.java)

    suspend fun getPrayerTimes(city: String, country: String): PrayerResponse {
        return api.getTimingsByCity(city, country)
    }
}
