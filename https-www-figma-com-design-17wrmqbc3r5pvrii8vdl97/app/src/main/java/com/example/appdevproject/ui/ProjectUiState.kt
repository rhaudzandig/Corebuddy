package com.example.appdevproject.ui

import com.example.appdevproject.data.ProjectTask
import com.example.appdevproject.data.TaskStatus

data class ProjectUiState(
    val tasks: List<ProjectTask> = emptyList()
) {
    val totalTasks: Int = tasks.size
    val completedTasks: Int = tasks.count { it.status == TaskStatus.Done }
    val activeTasks: Int = totalTasks - completedTasks
}
