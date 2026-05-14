package com.example.appdevproject.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters

@Database(
    entities = [ProjectTask::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(AppTypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun projectTaskDao(): ProjectTaskDao

    companion object {
        fun create(context: Context): AppDatabase {
            return Room.databaseBuilder(
                context.applicationContext,
                AppDatabase::class.java,
                "appdev-project.db"
            )
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}

class AppTypeConverters {
    @TypeConverter
    fun priorityToString(priority: TaskPriority): String = priority.name

    @TypeConverter
    fun stringToPriority(value: String): TaskPriority = TaskPriority.valueOf(value)

    @TypeConverter
    fun statusToString(status: TaskStatus): String = status.name

    @TypeConverter
    fun stringToStatus(value: String): TaskStatus = TaskStatus.valueOf(value)
}
