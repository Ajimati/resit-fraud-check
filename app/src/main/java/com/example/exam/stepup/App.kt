package com.example.exam.stepup

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("resit-fraud-check", "engine ready=$ok ($message)") }
    }
}
