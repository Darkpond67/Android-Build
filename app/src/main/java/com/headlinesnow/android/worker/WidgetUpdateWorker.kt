package com.headlinesnow.android.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.headlinesnow.android.data.repository.NewsRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class WidgetUpdateWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val newsRepository: NewsRepository // This dependency will now be injected by Hilt
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        // Your worker logic goes here...
        // For example: newsRepository.updateWidgetData()
        return Result.success()
    }
}