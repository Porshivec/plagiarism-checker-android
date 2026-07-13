package com.antiplagiарism.todo.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.antiplagiарism.todo.database.CategoryEntity
import com.antiplagiарism.todo.repository.CategoryRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import timber.log.Timber

class CategoryViewModel(private val repository: CategoryRepository) : ViewModel() {

    val allCategories: StateFlow<List<CategoryEntity>> = repository.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun addCategory(name: String, color: String) {
        viewModelScope.launch {
            try {
                val category = CategoryEntity(name = name, color = color)
                repository.insertCategory(category)
                Timber.d("Создана категория: $name")
            } catch (e: Exception) {
                Timber.e(e, "Ошибка создания категории")
            }
        }
    }

    fun deleteCategory(category: CategoryEntity) {
        viewModelScope.launch {
            try {
                repository.deleteCategory(category)
                Timber.d("Удалена категория: ${category.name}")
            } catch (e: Exception) {
                Timber.e(e, "Ошибка удаления")
            }
        }
    }
}
