package com.mertologue.fettahai.ui.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.mertologue.fettahai.data.model.PrayerData
import com.mertologue.fettahai.data.repository.PrayerTimesRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val data: PrayerData) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

data class Hadith(val text: String, val source: String)
data class IslamicFact(val question: String, val answer: String)

class HomeViewModel : ViewModel() {
    private val repository = PrayerTimesRepository()

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _countdown = MutableStateFlow("")
    val countdown: StateFlow<String> = _countdown.asStateFlow()

    private val _nextPrayer = MutableStateFlow("")
    val nextPrayer: StateFlow<String> = _nextPrayer.asStateFlow()

    private val _dailyHadith = MutableStateFlow(Hadith("İman etmedikçe cennete giremezsiniz, birbirinizi sevmedikçe de iman etmiş olmazsınız.", "Müslim"))
    val dailyHadith: StateFlow<Hadith> = _dailyHadith.asStateFlow()

    private val _dailyFact = MutableStateFlow(IslamicFact("Soru: İslam\u0027ın temel şartları nelerdir?", "Cevap: Kelime-i Şahadet getirmek, Namaz kılmak, Zekat vermek, Oruç tutmak ve Hac\u0027ca gitmektir."))
    val dailyFact: StateFlow<IslamicFact> = _dailyFact.asStateFlow()

    private var countdownJob: Job? = null

    init {
        fetchPrayerTimes()
    }

    private fun fetchPrayerTimes() {
        viewModelScope.launch {
            try {
                val response = repository.getPrayerTimes("Istanbul", "Turkey")
                _uiState.value = HomeUiState.Success(response.data)
                startCountdown(response.data.timings)
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Ezan vakitleri alınamadı.")
            }
        }
    }

    private fun startCountdown(timings: com.mertologue.fettahai.data.model.Timings) {
        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            while (true) {
                val now = LocalTime.now()
                val prayerTimes = listOf(
                    "İmsak" to timings.imsak,
                    "Güneş" to timings.gunes,
                    "Öğle" to timings.ogle,
                    "İkindi" to timings.ikindi,
                    "Akşam" to timings.aksam,
                    "Yatsı" to timings.yatsi
                )

                val next = prayerTimes.firstOrNull { 
                    LocalTime.parse(it.second) > now 
                } ?: prayerTimes.first() // If all passed, next is tomorrow's imsak

                _nextPrayer.value = next.first
                val nextTime = LocalTime.parse(next.second)
                
                var diff = now.until(nextTime, ChronoUnit.SECONDS)
                if (diff < 0) diff += 24 * 3600 // Handle next day

                val hours = diff / 3600
                val minutes = (diff % 3600) / 60
                val seconds = diff % 60
                
                _countdown.value = String.format(java.util.Locale.getDefault(), "%02ds %02ddk %02ds", hours, minutes, seconds)
                delay(1000)
            }
        }
    }
}
