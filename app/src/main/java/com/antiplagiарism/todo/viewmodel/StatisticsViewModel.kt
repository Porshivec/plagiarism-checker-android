package com.antiplagiарism.todo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.antiplagiарism.todo.repository.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn

class StatisticsViewModel(repository: TaskRepository) : ViewModel() {

    val totalTasks: StateFlow<Int> = repository.getTotalTasksCount()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val completedTasks: StateFlow<Int> = repository.getCompletedTasksCount()
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val highPriorityTasks: StateFlow<Int> = repository.getTasksCountByPriority(3)
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val mediumPriorityTasks: StateFlow<Int> = repository.getTasksCountByPriority(2)
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    val lowPriorityTasks: StateFlow<Int> = repository.getTasksCountByPriority(1)
        .stateIn(viewModelScope, SharingStarted.Lazily, 0)

    fun getCompletionPercentage(total: Int, completed: Int): Int {
        return if (total > 0) (completed * 100) / total else 0
    }
}
