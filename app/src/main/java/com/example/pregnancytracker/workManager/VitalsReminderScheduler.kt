package com.example.pregnancytracker.workManager


import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.concurrent.TimeUnit

object VitalsReminderScheduler {

    fun schedule(context: Context) {

        val workRequest =
            PeriodicWorkRequestBuilder<VitalsReminderWorker>(
                15, TimeUnit.MINUTES
            ).build()

        WorkManager.getInstance(context).enqueueUniquePeriodicWork(
            "VitalsReminderWork",
            ExistingPeriodicWorkPolicy.UPDATE,
            workRequest
        )
    }
}