package com.omniguard.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.omniguard.data.Task
import com.omniguard.data.TaskDao

@Database(entities = [Task::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun taskDao(): TaskDao
}
