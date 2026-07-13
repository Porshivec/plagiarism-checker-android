package com.antiplagiарism.todo.repository

import com.antiplagiарism.todo.database.TaskDao
import com.antiplagiарism.todo.database.TaskEntity
import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {

    suspend fun insertTask(task: TaskEntity): Long {
        return taskDao.insertTask(task)
    }

    suspend fun updateTask(task: TaskEntity) {
        taskDao.updateTask(task)
    }

    suspend fun deleteTask(task: TaskEntity) {
        taskDao.deleteTask(task)
    }

    fun getAllTasks(): Flow<List<TaskEntity>> {
        return taskDao.getAllTasks()
    }

    suspend fun getTaskById(id: Int): TaskEntity? {
        return taskDao.getTaskById(id)
    }

    fun getTasksByCategory(categoryId: Int): Flow<List<TaskEntity>> {
        return taskDao.getTasksByCategory(categoryId)
    }

    fun getTasksByStatus(completed: Boolean): Flow<List<TaskEntity>> {
        return taskDao.getTasksByStatus(completed)
    }

    fun searchTasks(query: String): Flow<List<TaskEntity>> {
        return taskDao.searchTasks(query)
    }

    fun getTasksByPriority(priority: Int): Flow<List<TaskEntity>> {
        return taskDao.getTasksByPriority(priority)
    }

    suspend fun deleteTaskById(id: Int) {
        taskDao.deleteTaskById(id)
    }

    fun getTotalTasksCount(): Flow<Int> {
        return taskDao.getTotalTasksCount()
    }

    fun getCompletedTasksCount(): Flow<Int> {
        return taskDao.getCompletedTasksCount()
    }

    fun getTasksCountByPriority(priority: Int): Flow<Int> {
        return taskDao.getTasksCountByPriority(priority)
    }

    suspend fun deleteAllTasks() {
        taskDao.deleteAllTasks()
    }
}
