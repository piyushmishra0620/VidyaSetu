package com.example.vidyasetu

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class for VidyaSetu, annotated with @HiltAndroidApp
 * to trigger Hilt's code generation and application-level dependency container.
 */
@HiltAndroidApp
class VidyaSetuApp : Application()
