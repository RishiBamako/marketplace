package com.rishi.marketplace.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.rishi.marketplace.domain.repository.AnalyticsRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
//import timber.log.Timber

@HiltWorker
class AnalyticsUploadWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val analyticsRepository: AnalyticsRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        return withContext(Dispatchers.IO) {
            try {
                val events = analyticsRepository.getPendingEvents()
                if (events.isNotEmpty()) {
                    // Simulate upload to server
                    // In a real app, you would send them via Retrofit
                  //  Timber.d("Uploading ${events.size} events")
                    // After successful upload, clear them
                    analyticsRepository.clearEvents(events)
                    Result.success()
                } else {
                    Result.success()
                }
            } catch (e: Exception) {
                // Retry later
                Result.retry()
            }
        }
    }
}