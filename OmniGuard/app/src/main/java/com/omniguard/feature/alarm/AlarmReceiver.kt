package com.omniguard.feature.alarm

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.omniguard.data.TaskRepository
import com.omniguard.feature.notification.NotificationHelper
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Inject

@AndroidEntryPoint
class AlarmReceiver : BroadcastReceiver() {

    @Inject
    lateinit var notificationHelper: NotificationHelper

    @Inject
    lateinit var repository: TaskRepository

    override fun onReceive(context: Context, intent: Intent) {
        val taskId = intent.getIntExtra("TASK_ID", -1)
        if (taskId != -1) {
            CoroutineScope(Dispatchers.IO).launch {
                val task = repository.getTask(taskId)
                task?.let {
                    notificationHelper.showTaskNotification(it.id, "Task Reminder", it.title)
                }
            }
        }
    }
}
