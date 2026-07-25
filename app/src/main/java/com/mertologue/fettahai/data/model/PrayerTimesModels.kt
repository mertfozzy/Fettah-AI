package com.mertologue.fettahai.data.model

import com.google.gson.annotations.SerializedName

data class PrayerResponse(
    val code: Int,
    val status: String,
    val data: PrayerData
)

data class PrayerData(
    val timings: Timings,
    val date: DateInfo
)

data class Timings(
    @SerializedName("Fajr") val imsak: String,
    @SerializedName("Sunrise") val gunes: String,
    @SerializedName("Dhuhr") val ogle: String,
    @SerializedName("Asr") val ikindi: String,
    @SerializedName("Maghrib") val aksam: String,
    @SerializedName("Isha") val yatsi: String
)

data class DateInfo(
    val readable: String,
    val timestamp: String,
    val hijri: HijriDate
)

data class HijriDate(
    val date: String,
    val format: String,
    val day: String,
    val month: HijriMonth,
    val year: String,
    val designation: Designation
)

data class HijriMonth(
    val number: Int,
    val en: String,
    val ar: String
)

data class Designation(
    val abbreviated: String,
    val expanded: String
)
