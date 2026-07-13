package com.antiplagiарism.todo.repository

import com.antiplagiарism.todo.database.CategoryDao
import com.antiplagiарism.todo.database.CategoryEntity
import kotlinx.coroutines.flow.Flow

class CategoryRepository(private val categoryDao: CategoryDao) {

    suspend fun insertCategory(category: CategoryEntity): Long {
        return categoryDao.insertCategory(category)
    }

    suspend fun updateCategory(category: CategoryEntity) {
        categoryDao.updateCategory(category)
    }

    suspend fun deleteCategory(category: CategoryEntity) {
        categoryDao.deleteCategory(category)
    }

    fun getAllCategories(): Flow<List<CategoryEntity>> {
        return categoryDao.getAllCategories()
    }

    suspend fun getCategoryById(id: Int): CategoryEntity? {
        return categoryDao.getCategoryById(id)
    }

    suspend fun deleteCategoryById(id: Int) {
        categoryDao.deleteCategoryById(id)
    }

    fun getCategoriesCount(): Flow<Int> {
        return categoryDao.getCategoriesCount()
    }

    suspend fun deleteAllCategories() {
        categoryDao.deleteAllCategories()
    }
}
