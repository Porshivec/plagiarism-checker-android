package com.antiplagiарism.todo.utils

import java.text.SimpleDateFormat
import java.util.*

fun Long.formatDate(): String {
    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
    return sdf.format(Date(this))
}

fun Long.formatDateTime(): String {
    val sdf = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    return sdf.format(Date(this))
}

fun getPriorityLabel(priority: Int): String {
    return when (priority) {
        1 -> "🟢 Низкий"
        2 -> "🟡 Средний"
        3 -> "🔴 Высокий"
        else -> "Неизвестный"
    }
}
