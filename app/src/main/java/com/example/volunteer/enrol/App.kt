package com.example.volunteer.enrol

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("volunteer-enrol-cam", "engine ready=$ok ($message)") }
    }
}
