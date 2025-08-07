package com.example.scheduler

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.example.apptraffic.AppTrafficWorker
import dagger.hilt.android.qualifiers.ActivityContext
import dagger.hilt.android.scopes.ActivityScoped
import java.util.concurrent.TimeUnit
import javax.inject.Inject
@ActivityScoped
class SchedulerImpl @Inject constructor(
    @ActivityContext private val context: Context
) {
    fun scheduleAppTrafficWorker() {
        val workRequest = PeriodicWorkRequestBuilder<AppTrafficWorker>(1, TimeUnit.HOURS).build()
        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "AppTraffic",
            ExistingPeriodicWorkPolicy.KEEP,
            workRequest
        )
    }
}