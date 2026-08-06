package com.mertologue.fettahai

import android.app.Application
import android.util.Log
import androidx.work.Configuration

class FettahApp : Application(), Configuration.Provider {

    override fun onCreate() {
        super.onCreate()
        // Herhangi bir ek Application başlatma işlemi buraya eklenebilir.
    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setMinimumLoggingLevel(if (BuildConfig.DEBUG) Log.DEBUG else Log.ERROR)
            .build()
}
