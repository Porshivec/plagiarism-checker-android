package com.antiplagiарism.todo.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val color: String = "#6200EE",  // Default purple
    val createdAt: Long = System.currentTimeMillis()
)
