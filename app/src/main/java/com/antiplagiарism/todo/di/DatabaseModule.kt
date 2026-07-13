package com.antiplagiарism.todo.di

import android.content.Context
import com.antiplagiарism.todo.database.AppDatabase
import com.antiplagiарism.todo.repository.CategoryRepository
import com.antiplagiарism.todo.repository.TaskRepository

object DatabaseModule {

    fun provideDatabase(context: Context): AppDatabase {
        return AppDatabase.getInstance(context)
    }

    fun provideTaskRepository(database: AppDatabase): TaskRepository {
        return TaskRepository(database.taskDao())
    }

    fun provideCategoryRepository(database: AppDatabase): CategoryRepository {
        return CategoryRepository(database.categoryDao())
    }
}
