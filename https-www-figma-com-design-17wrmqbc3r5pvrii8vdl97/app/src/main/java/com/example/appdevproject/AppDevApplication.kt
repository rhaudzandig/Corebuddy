package com.example.appdevproject

import android.app.Application
import com.example.appdevproject.data.AppDatabase
import com.example.appdevproject.data.ProjectRepository

class AppDevApplication : Application() {
    val database: AppDatabase by lazy { AppDatabase.create(this) }
    val repository: ProjectRepository by lazy { ProjectRepository(database.projectTaskDao()) }
}
