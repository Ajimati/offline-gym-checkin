package com.example.gym.sync

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("offline-gym-checkin", "engine ready=$ok ($message)") }
    }
}
