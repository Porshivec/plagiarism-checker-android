package com.antiplagiарism.todo.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.antiplagiарism.todo.database.TaskEntity
import com.antiplagiарism.todo.databinding.ItemTaskBinding
import java.text.SimpleDateFormat
import java.util.*

class TaskAdapter(
    private val onTaskClick: (TaskEntity) -> Unit,
    private val onTaskToggle: (TaskEntity) -> Unit,
    private val onTaskDelete: (TaskEntity) -> Unit
) : ListAdapter<TaskEntity, TaskAdapter.TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val binding = ItemTaskBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TaskViewHolder(binding, onTaskClick, onTaskToggle, onTaskDelete)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class TaskViewHolder(
        private val binding: ItemTaskBinding,
        private val onTaskClick: (TaskEntity) -> Unit,
        private val onTaskToggle: (TaskEntity) -> Unit,
        private val onTaskDelete: (TaskEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(task: TaskEntity) {
            binding.apply {
                tvTitle.text = task.title
                tvDescription.text = task.description.ifEmpty { "Нет описания" }
                
                // Установка приоритета
                tvPriority.text = when (task.priority) {
                    3 -> "🔴 Высокий"
                    2 -> "🟡 Средний"
                    else -> "🟢 Низкий"
                }

                // Установка статуса
                cbCompleted.isChecked = task.isCompleted
                tvTitle.alpha = if (task.isCompleted) 0.5f else 1f

                // Дата
                if (task.dueDate != null) {
                    val sdf = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
                    tvDueDate.text = sdf.format(Date(task.dueDate))
                } else {
                    tvDueDate.text = "Нет даты"
                }

                // Обработчики событий
                root.setOnClickListener { onTaskClick(task) }
                cbCompleted.setOnCheckedChangeListener { _, _ ->
                    onTaskToggle(task.copy(isCompleted = !task.isCompleted))
                }
                btnDelete.setOnClickListener { onTaskDelete(task) }
            }
        }
    }

    class TaskDiffCallback : DiffUtil.ItemCallback<TaskEntity>() {
        override fun areItemsTheSame(oldItem: TaskEntity, newItem: TaskEntity) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: TaskEntity, newItem: TaskEntity) =
            oldItem == newItem
    }
}
