package com.example.locker.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("outdoor-locker-tuning", "engine ready=$ok ($message)") }
    }
}
