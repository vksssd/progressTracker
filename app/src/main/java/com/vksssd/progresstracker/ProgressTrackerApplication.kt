package com.vksssd.progresstracker

import android.app.Application
import androidx.work.Configuration
import dagger.hilt.android.HiltAndroidApp
import androidx.hilt.work.HiltWorkerFactory
import javax.inject.Inject

@HiltAndroidApp
class ProgressTrackerApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var  workerFactory: HiltWorkerFactory

//    lateinit var  workerFactory: WorkerFactory
    override fun onCreate() {
        super.onCreate()


    }

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder().setWorkerFactory(workerFactory).setMinimumLoggingLevel(if (BuildConfig.DEBUG) android.util.Log.DEBUG else android.util.Log.ERROR).build()
}

//class HiltWorkerFactory {
//
//}
