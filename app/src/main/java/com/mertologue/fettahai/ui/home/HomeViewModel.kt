package com.mertologue.fettahai.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mertologue.fettahai.data.model.PrayerData
import com.mertologue.fettahai.data.repository.DailyContentRepository
import com.mertologue.fettahai.data.repository.DailyDua
import com.mertologue.fettahai.data.repository.DailyHadith
import com.mertologue.fettahai.data.repository.DailyVerse
import com.mertologue.fettahai.data.repository.PreferenceManager
import com.mertologue.fettahai.data.repository.PrayerTimesRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.time.LocalTime
import java.time.temporal.ChronoUnit

sealed class HomeUiState {
    object Loading : HomeUiState()
    data class Success(val data: PrayerData) : HomeUiState()
    data class Error(val message: String) : HomeUiState()
}

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = PrayerTimesRepository()
    private val preferenceManager = PreferenceManager(application)

    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private val _countdown = MutableStateFlow("")
    val countdown: StateFlow<String> = _countdown.asStateFlow()

    private val _nextPrayer = MutableStateFlow("")
    val nextPrayer: StateFlow<String> = _nextPrayer.asStateFlow()

    private val _dailyVerse = MutableStateFlow(DailyContentRepository.getDailyVerse())
    val dailyVerse: StateFlow<DailyVerse> = _dailyVerse.asStateFlow()

    private val _dailyHadith = MutableStateFlow(DailyContentRepository.getDailyHadith())
    val dailyHadith: StateFlow<DailyHadith> = _dailyHadith.asStateFlow()

    private val _dailyDua = MutableStateFlow(DailyContentRepository.getDailyDua())
    val dailyDua: StateFlow<DailyDua> = _dailyDua.asStateFlow()

    val userName: StateFlow<String?> = preferenceManager.userName.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = null
    )

    private var countdownJob: Job? = null

    init {
        fetchPrayerTimes()
    }

    private fun fetchPrayerTimes() {
        viewModelScope.launch {
            try {
                // Using Istanbul/Turkey as a default for localization
                val response = repository.getPrayerTimes("Istanbul", "Turkey") 
                _uiState.value = HomeUiState.Success(response.data)
                startCountdown(response.data.timings)
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Namaz vakitleri alınamadı.")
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
                } ?: prayerTimes.first()

                _nextPrayer.value = next.first
                val nextTime = LocalTime.parse(next.second)
                
                var diff = now.until(nextTime, ChronoUnit.SECONDS)
                if (diff < 0) diff += 24 * 3600

                val hours = diff / 3600
                val minutes = (diff % 3600) / 60
                val seconds = diff % 60
                
                _countdown.value = String.format(java.util.Locale.getDefault(), "%02d:%02d:%02d", hours, minutes, seconds)
                delay(1000)
            }
        }
    }
}
