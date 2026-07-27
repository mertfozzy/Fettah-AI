package com.mertologue.fettahai.tools

import android.app.Application
import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.google.android.gms.location.LocationServices
import com.google.android.gms.maps.model.LatLng
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "fettah_tools")

data class Mosque(val name: String, val location: LatLng, val distance: String)
data class QuizQuestion(val question: String, val options: List<String>, val correctAnswerIndex: Int, val explanation: String)

class ToolsViewModel(application: Application) : AndroidViewModel(application) {

    private val sensorManager = QiblaSensorManager(application)
    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(application)
    private val vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vibratorManager = application.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vibratorManager.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        application.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    // Qibla
    val heading: StateFlow<Float> = sensorManager.getHeadingFlow()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0f)

    private val _qiblaAngle = MutableStateFlow(158f) // Default for Istanbul
    val qiblaAngle: StateFlow<Float> = _qiblaAngle.asStateFlow()

    // Nearby Mosques
    private val _nearbyMosques = MutableStateFlow<List<Mosque>>(emptyList())
    val nearbyMosques: StateFlow<List<Mosque>> = _nearbyMosques.asStateFlow()

    // Quiz
    private val _quizQuestion = MutableStateFlow(
        QuizQuestion(
            "Which of the pillars of Islam is a financial obligation?",
            listOf("Prayer (Salah)", "Fasting (Sawm)", "Almsgiving (Zakat)", "Pilgrimage (Hajj)"),
            2,
            "Zakat is the requirement that certain Muslims, who are wealthy enough, must give a portion of their wealth to the poor."
        )
    )
    val quizQuestion: StateFlow<QuizQuestion> = _quizQuestion.asStateFlow()

    private val _selectedOptionIndex = MutableStateFlow<Int?>(null)
    val selectedOptionIndex: StateFlow<Int?> = _selectedOptionIndex.asStateFlow()

    // Progress
    private val PROGRESS_KEY = intPreferencesKey("weekly_progress")
    val weeklyProgress: StateFlow<Int> = application.dataStore.data
        .map { it[PROGRESS_KEY] ?: 0 }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    // Zikirmatik
    private val _zikirCount = MutableStateFlow(0)
    val zikirCount: StateFlow<Int> = _zikirCount.asStateFlow()
    val zikirLimit = MutableStateFlow(33)

    init {
        fetchNearbyMosques()
    }

    private fun fetchNearbyMosques() {
        // Mock data for demo
        _nearbyMosques.value = listOf(
            Mosque("Regent's Park Mosque", LatLng(51.5284, -0.1654), "1.2km"),
            Mosque("East London Mosque", LatLng(51.5175, -0.0655), "3.5km")
        )
    }

    fun selectQuizOption(index: Int) {
        if (_selectedOptionIndex.value != null) return
        _selectedOptionIndex.value = index
        if (index == _quizQuestion.value.correctAnswerIndex) {
            vibrate(50)
        } else {
            vibrate(200)
        }
    }

    fun updateProgress(delta: Int) {
        viewModelScope.launch {
            getApplication<Application>().dataStore.edit { prefs ->
                val current = prefs[PROGRESS_KEY] ?: 0
                prefs[PROGRESS_KEY] = (current + delta).coerceIn(0, 100)
            }
        }
    }

    fun incrementZikir() {
        _zikirCount.value++
        vibrate(50)
    }

    fun resetZikir() {
        _zikirCount.value = 0
    }

    private fun vibrate(duration: Long) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(duration, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(duration)
        }
    }
}
