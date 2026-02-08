package com.societyapp

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class SocietyApplication : Application() {
    
    override fun onCreate() {
        super.onCreate()
    }
}