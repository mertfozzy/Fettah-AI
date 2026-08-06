package com.mertologue.fettahai.ui.home

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mertologue.fettahai.data.model.PrayerData
import com.mertologue.fettahai.data.repository.DailyAdvice
import com.mertologue.fettahai.data.repository.DailyContentRepository
import com.mertologue.fettahai.data.repository.DailyDua
import com.mertologue.fettahai.data.repository.DailyHadith
import com.mertologue.fettahai.data.repository.DailyVerse
import com.mertologue.fettahai.data.repository.PreferenceManager
import com.mertologue.fettahai.data.repository.PrayerTimesRepository
import com.mertologue.fettahai.notifications.PrayerNotificationManager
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

    private val _dailyAdvice = MutableStateFlow(DailyContentRepository.getDailyAdvice())
    val dailyAdvice: StateFlow<DailyAdvice> = _dailyAdvice.asStateFlow()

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
                _uiState.value = HomeUiState.Loading
                val response = repository.getPrayerTimes("Istanbul", "Turkey") 
                _uiState.value = HomeUiState.Success(response.data)
                
                val timings = response.data.timings
                val parsedTimings = listOf(
                    "İmsak" to tryParseTime(timings.imsak),
                    "Güneş" to tryParseTime(timings.gunes),
                    "Öğle" to tryParseTime(timings.ogle),
                    "İkindi" to tryParseTime(timings.ikindi),
                    "Akşam" to tryParseTime(timings.aksam),
                    "Yatsı" to tryParseTime(timings.yatsi)
                ).filter { it.second != null } as List<Pair<String, LocalTime>>

                if (parsedTimings.isNotEmpty()) {
                    startCountdown(parsedTimings)
                    // Schedule notifications
                    val notificationManager = PrayerNotificationManager(getApplication())
                    parsedTimings.forEach { (name, time) ->
                        notificationManager.schedulePrayerAlarm(name, time.toString())
                    }
                }
            } catch (e: Exception) {
                _uiState.value = HomeUiState.Error("Namaz vakitleri alınamadı: ${e.localizedMessage}")
            }
        }
    }

    private fun tryParseTime(timeStr: String): LocalTime? {
        return try {
            LocalTime.parse(timeStr.take(5)) // Take HH:mm to avoid parsing issues with extras
        } catch (e: Exception) {
            null
        }
    }

    private fun startCountdown(prayerTimes: List<Pair<String, LocalTime>>) {
        countdownJob?.cancel()
        countdownJob = viewModelScope.launch {
            while (true) {
                val now = LocalTime.now()
                
                val next = prayerTimes.firstOrNull { it.second > now } 
                    ?: prayerTimes.first()

                _nextPrayer.value = next.first
                val nextTime = next.second
                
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
