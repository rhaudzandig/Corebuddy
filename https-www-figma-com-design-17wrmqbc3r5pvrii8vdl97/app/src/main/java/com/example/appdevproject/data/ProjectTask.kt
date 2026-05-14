package com.example.appdevproject.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "project_tasks")
data class ProjectTask(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val category: String,
    val priority: TaskPriority,
    val status: TaskStatus,
    val dueDate: String,
    val notes: String
)

enum class TaskPriority {
    Low,
    Medium,
    High
}

enum class TaskStatus {
    Planned,
    InProgress,
    Done
}
