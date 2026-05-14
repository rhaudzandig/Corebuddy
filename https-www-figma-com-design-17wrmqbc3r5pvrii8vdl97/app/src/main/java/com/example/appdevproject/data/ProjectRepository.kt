package com.example.appdevproject.data

import kotlinx.coroutines.flow.Flow

class ProjectRepository(
    private val dao: ProjectTaskDao
) {
    val tasks: Flow<List<ProjectTask>> = dao.observeTasks()

    suspend fun save(task: ProjectTask) {
        if (task.id == 0L) {
            dao.insert(task)
        } else {
            dao.update(task)
        }
    }

    suspend fun delete(task: ProjectTask) {
        dao.delete(task)
    }
}
