package com.mertologue.fettahai.data.api

import com.mertologue.fettahai.data.model.PrayerResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface AladhanApiService {
    @GET("v1/timingsByCity")
    suspend fun getTimingsByCity(
        @Query("city") city: String,
        @Query("country") country: String,
        @Query("method") method: Int = 13 // Diyanet method
    ): PrayerResponse
}
