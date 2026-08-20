package com.example.wallet.gate

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("quick-unlock-scan", "engine ready=$ok ($message)") }
    }
}
