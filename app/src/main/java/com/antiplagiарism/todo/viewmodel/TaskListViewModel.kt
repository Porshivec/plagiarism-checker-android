package com.antiplagiарism.todo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.antiplagiарism.todo.database.TaskEntity
import com.antiplagiарism.todo.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import timber.log.Timber

class TaskListViewModel(private val repository: TaskRepository) : ViewModel() {

    val allTasks: StateFlow<List<TaskEntity>> = repository.getAllTasks()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val completedTasks: StateFlow<List<TaskEntity>> = repository.getTasksByStatus(true)
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val activeTasks: StateFlow<List<TaskEntity>> = repository.getTasksByStatus(false)
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val totalCount: StateFlow<Int> = repository.getTotalTasksCount()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val completedCount: StateFlow<Int> = repository.getCompletedTasksCount()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    fun updateTask(task: TaskEntity) {
        viewModelScope.launch {
            try {
                repository.updateTask(task)
                Timber.d("Обновлена задача: ${task.title}")
            } catch (e: Exception) {
                Timber.e(e, "Ошибка редактирования")
            }
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            try {
                repository.deleteTask(task)
                Timber.d("Удалена задача: ${task.title}")
            } catch (e: Exception) {
                Timber.e(e, "Ошибка удаления")
            }
        }
    }

    fun toggleTaskCompletion(task: TaskEntity) {
        updateTask(task.copy(isCompleted = !task.isCompleted))
    }

    fun searchTasks(query: String): StateFlow<List<TaskEntity>> = repository.searchTasks(query)
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
}
