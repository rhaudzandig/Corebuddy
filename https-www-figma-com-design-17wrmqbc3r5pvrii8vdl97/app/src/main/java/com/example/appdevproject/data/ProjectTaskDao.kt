package com.example.appdevproject.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ProjectTaskDao {
    @Query("SELECT * FROM project_tasks ORDER BY id DESC")
    fun observeTasks(): Flow<List<ProjectTask>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(task: ProjectTask)

    @Update
    suspend fun update(task: ProjectTask)

    @Delete
    suspend fun delete(task: ProjectTask)
}
