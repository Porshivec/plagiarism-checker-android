package com.antiplagiарism.todo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.antiplagiарism.todo.database.TaskEntity
import com.antiplagiарism.todo.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import timber.log.Timber

class TaskDetailViewModel(private val repository: TaskRepository) : ViewModel() {

    private val _task = MutableStateFlow<TaskEntity?>(null)
    val task: StateFlow<TaskEntity?> = _task

    fun loadTask(id: Int) {
        viewModelScope.launch {
            try {
                _task.value = repository.getTaskById(id)
            } catch (e: Exception) {
                Timber.e(e, "Ошибка загрузки задачи")
            }
        }
    }

    fun createTask(title: String, description: String, categoryId: Int, priority: Int) {
        viewModelScope.launch {
            try {
                val task = TaskEntity(
                    title = title,
                    description = description,
                    categoryId = categoryId,
                    priority = priority
                )
                repository.insertTask(task)
                Timber.d("Создана новая задача: $title")
            } catch (e: Exception) {
                Timber.e(e, "Ошибка создания")
            }
        }
    }

    fun updateTask(title: String, description: String, categoryId: Int, priority: Int) {
        val currentTask = _task.value ?: return
        viewModelScope.launch {
            try {
                val updatedTask = currentTask.copy(
                    title = title,
                    description = description,
                    categoryId = categoryId,
                    priority = priority,
                    updatedAt = System.currentTimeMillis()
                )
                repository.updateTask(updatedTask)
                _task.value = updatedTask
                Timber.d("Обновлена задача: $title")
            } catch (e: Exception) {
                Timber.e(e, "Ошибка обновления")
            }
        }
    }
}
