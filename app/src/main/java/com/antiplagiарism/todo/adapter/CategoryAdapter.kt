package com.antiplagiарism.todo.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.antiplagiарism.todo.database.CategoryEntity
import com.antiplagiарism.todo.databinding.ItemCategoryBinding

class CategoryAdapter(
    private val onCategoryClick: (CategoryEntity) -> Unit,
    private val onCategoryDelete: (CategoryEntity) -> Unit
) : ListAdapter<CategoryEntity, CategoryAdapter.CategoryViewHolder>(CategoryDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CategoryViewHolder {
        val binding = ItemCategoryBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CategoryViewHolder(binding, onCategoryClick, onCategoryDelete)
    }

    override fun onBindViewHolder(holder: CategoryViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class CategoryViewHolder(
        private val binding: ItemCategoryBinding,
        private val onCategoryClick: (CategoryEntity) -> Unit,
        private val onCategoryDelete: (CategoryEntity) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(category: CategoryEntity) {
            binding.apply {
                tvCategoryName.text = category.name
                
                try {
                    colorCircle.setBackgroundColor(Color.parseColor(category.color))
                } catch (e: Exception) {
                    colorCircle.setBackgroundColor(Color.parseColor("#6200EE"))
                }

                root.setOnClickListener { onCategoryClick(category) }
                btnDeleteCategory.setOnClickListener { onCategoryDelete(category) }
            }
        }
    }

    class CategoryDiffCallback : DiffUtil.ItemCallback<CategoryEntity>() {
        override fun areItemsTheSame(oldItem: CategoryEntity, newItem: CategoryEntity) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: CategoryEntity, newItem: CategoryEntity) =
            oldItem == newItem
    }
}
