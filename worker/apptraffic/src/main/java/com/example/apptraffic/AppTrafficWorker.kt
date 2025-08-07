package com.example.apptraffic

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.traffic.repository.TrafficRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class AppTrafficWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val trafficRepo: TrafficRepository
) : CoroutineWorker(context, workerParams)  {
    override suspend fun doWork(): Result {
        val traffic = trafficRepo.getAppTrafficList()
        // process or upload
        return Result.success()
    }
}