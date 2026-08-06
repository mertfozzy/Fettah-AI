package com.mertologue.fettahai.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class PreferenceManager(private val context: Context) {
    companion object {
        val USER_NAME = stringPreferencesKey("user_name")
        val CITY = stringPreferencesKey("city")
        val COUNTRY = stringPreferencesKey("country")
        val AUTO_LOCATION = booleanPreferencesKey("auto_location")
        val NOTIFICATIONS_ENABLED = booleanPreferencesKey("notifications_enabled")
        val IMS_NOTIF = booleanPreferencesKey("ims_notif")
        val SUN_NOTIF = booleanPreferencesKey("sun_notif")
        val DZU_NOTIF = booleanPreferencesKey("dzu_notif")
        val ASR_NOTIF = booleanPreferencesKey("asr_notif")
        val MAG_NOTIF = booleanPreferencesKey("mag_notif")
        val ISH_NOTIF = booleanPreferencesKey("ish_notif")
        val NOTIF_SOUND_TYPE = stringPreferencesKey("notif_sound_type")
        val CALCULATION_METHOD = intPreferencesKey("calculation_method")
        val DARK_MODE = booleanPreferencesKey("dark_mode")
        val KAZA_PRAYERS = stringPreferencesKey("kaza_prayers") // Will store JSON or semi-colon separated
        val KAZA_FASTS = intPreferencesKey("kaza_fasts")
    }

    val userName: Flow<String?> = context.dataStore.data.map { it[USER_NAME] }
    val city: Flow<String> = context.dataStore.data.map { it[CITY] ?: "Istanbul" }
    val country: Flow<String> = context.dataStore.data.map { it[COUNTRY] ?: "Turkey" }
    val autoLocation: Flow<Boolean> = context.dataStore.data.map { it[AUTO_LOCATION] ?: true }
    val notificationsEnabled: Flow<Boolean> = context.dataStore.data.map { it[NOTIFICATIONS_ENABLED] ?: true }
    
    val imsNotif: Flow<Boolean> = context.dataStore.data.map { it[IMS_NOTIF] ?: true }
    val sunNotif: Flow<Boolean> = context.dataStore.data.map { it[SUN_NOTIF] ?: true }
    val dzuNotif: Flow<Boolean> = context.dataStore.data.map { it[DZU_NOTIF] ?: true }
    val asrNotif: Flow<Boolean> = context.dataStore.data.map { it[ASR_NOTIF] ?: true }
    val magNotif: Flow<Boolean> = context.dataStore.data.map { it[MAG_NOTIF] ?: true }
    val ishNotif: Flow<Boolean> = context.dataStore.data.map { it[ISH_NOTIF] ?: true }

    val notifSoundType: Flow<String> = context.dataStore.data.map { it[NOTIF_SOUND_TYPE] ?: "Adhan" }
    val calculationMethod: Flow<Int> = context.dataStore.data.map { it[CALCULATION_METHOD] ?: 13 }
    val darkMode: Flow<Boolean?> = context.dataStore.data.map { it[DARK_MODE] }
    
    val kazaFasts: Flow<Int> = context.dataStore.data.map { it[KAZA_FASTS] ?: 0 }

    suspend fun saveUserName(name: String) = context.dataStore.edit { it[USER_NAME] = name }
    suspend fun saveLocation(city: String, country: String) = context.dataStore.edit { 
        it[CITY] = city
        it[COUNTRY] = country
    }
    suspend fun setAutoLocation(enabled: Boolean) = context.dataStore.edit { it[AUTO_LOCATION] = enabled }
    suspend fun setNotificationsEnabled(enabled: Boolean) = context.dataStore.edit { it[NOTIFICATIONS_ENABLED] = enabled }
    
    suspend fun setPrayerNotif(key: Preferences.Key<Boolean>, enabled: Boolean) = context.dataStore.edit { it[key] = enabled }
    
    suspend fun setNotifSoundType(type: String) = context.dataStore.edit { it[NOTIF_SOUND_TYPE] = type }
    suspend fun setCalculationMethod(method: Int) = context.dataStore.edit { it[CALCULATION_METHOD] = method }
    suspend fun setDarkMode(enabled: Boolean) = context.dataStore.edit { it[DARK_MODE] = enabled }
    suspend fun updateKazaFasts(delta: Int) = context.dataStore.edit { 
        val current = it[KAZA_FASTS] ?: 0
        it[KAZA_FASTS] = (current + delta).coerceAtLeast(0)
    }
}
