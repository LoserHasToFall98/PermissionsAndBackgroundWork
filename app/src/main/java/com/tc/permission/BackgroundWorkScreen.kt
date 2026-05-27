package com.tc.permission

import android.content.Context
import android.util.Log
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.work.Constraints
import androidx.work.ExistingWorkPolicy
import androidx.work.NetworkType
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import kotlinx.coroutines.delay
import kotlinx.coroutines.runBlocking


class SyncMyDataWorker(
    context: Context,
    workerParams: WorkerParameters
) :
    Worker(
        context,
        workerParams
    ) {
    override fun doWork(): Result {
        var i = 100
        while (i > 0){
            Log.d("WRK_PER", "Background working $i")
            runBlocking {
                delay(100)
            }
            i--
        }
        return Result.Success()
    }

}

@Composable
fun ColumnScope.BackgroundWorkScreen(modifier: Modifier = Modifier) {

    val context = LocalContext.current

    Button({
        val oneTimeWork =
            OneTimeWorkRequestBuilder<SyncMyDataWorker>()
                .setConstraints(
                    Constraints.Builder()
                    .setRequiresCharging(true)
                    .setRequiredNetworkType(NetworkType.CONNECTED)
                        .build()
                )
                .build()

        WorkManager
            .getInstance(context)
            .enqueueUniqueWork(
                "my_worker_515",
                ExistingWorkPolicy.REPLACE,
                oneTimeWork
            )

        WorkManager.getInstance(context)
            .cancelUniqueWork("my_worker_515")

        Log.d("WRK_PER", "One time work scheduled")

    }) {
        Text("Launch Background work")
    }
}