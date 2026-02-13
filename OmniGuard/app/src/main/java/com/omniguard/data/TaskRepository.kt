package com.omniguard.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TaskRepository @Inject constructor(
    private val taskDao: TaskDao,
    private val alarmScheduler: com.omniguard.feature.alarm.AlarmScheduler
) {
    val allTasks: Flow<List<Task>> = taskDao.getAllTasks()
    val activeTasks: Flow<List<Task>> = taskDao.getActiveTasks()

    suspend fun getTask(id: Int): Task? {
        return taskDao.getTaskById(id)
    }

    suspend fun addTask(task: Task) {
        val id = taskDao.insertTask(task)
        if (task.dueDate != null) {
            val taskWithId = task.copy(id = id.toInt())
            try {
                val dateTime = java.time.LocalDateTime.parse(task.dueDate)
                alarmScheduler.schedule(taskWithId, dateTime)
            } catch (e: Exception) {
                // Handle parsing error
            }
        }
        // TODO: Sync to Firebase
    }

    suspend fun updateTask(task: Task) {
        taskDao.updateTask(task)
        if (task.dueDate != null) {
            try {
                val dateTime = java.time.LocalDateTime.parse(task.dueDate)
                alarmScheduler.schedule(task, dateTime)
            } catch (e: Exception) {
                // Handle parsing error
            }
        } else {
            alarmScheduler.cancel(task)
        }
        // TODO: Sync to Firebase
    }

    suspend fun deleteTask(task: Task) {
        taskDao.deleteTask(task)
        alarmScheduler.cancel(task)
        // TODO: Sync to Firebase
    }
}
