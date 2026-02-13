package com.omniguard.data

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime

enum class TaskUrgency {
    LOW, MEDIUM, HIGH, CRITICAL
}

enum class TaskCategory {
    HOME, OFFICE, BUSINESS, GYM, OTHER
}

@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String = "",
    val category: TaskCategory = TaskCategory.OTHER,
    val dueDate: String? = null, // Stored as ISOString
    val urgency: TaskUrgency = TaskUrgency.LOW,
    val isCompleted: Boolean = false,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val locationName: String? = null,
    val isSynced: Boolean = false // For Firebase sync
)
