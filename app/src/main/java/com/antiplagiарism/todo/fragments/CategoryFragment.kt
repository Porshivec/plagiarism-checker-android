package com.antiplagiарism.todo.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.antiplagiарism.todo.adapter.CategoryAdapter
import com.antiplagiарism.todo.database.AppDatabase
import com.antiplagiарism.todo.database.CategoryEntity
import com.antiplagiарism.todo.databinding.FragmentCategoryBinding
import com.antiplagiарism.todo.di.DatabaseModule
import com.antiplagiарism.todo.repository.CategoryRepository
import com.antiplagiарism.todo.viewmodel.CategoryViewModel
import kotlinx.coroutines.launch
import timber.log.Timber

class CategoryFragment : Fragment() {

    private lateinit var binding: FragmentCategoryBinding
    private lateinit var viewModel: CategoryViewModel
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var repository: CategoryRepository

    private val colors = listOf(
        "#6200EE", "#FF0000", "#00FF00", "#0000FF",
        "#FFFF00", "#00FFFF", "#FF00FF", "#FFA500"
    )
    private var currentColorIndex = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentCategoryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Инициализация
        setupDatabase()
        setupRecyclerView()
        setupListeners()
        observeCategories()
    }

    private fun setupDatabase() {
        val database = DatabaseModule.provideDatabase(requireContext())
        repository = DatabaseModule.provideCategoryRepository(database)
        viewModel = CategoryViewModel(repository)
    }

    private fun setupRecyclerView() {
        categoryAdapter = CategoryAdapter(
            onCategoryClick = { category ->
                Timber.d("Нажата категория: ${category.name}")
            },
            onCategoryDelete = { category ->
                Timber.d("Удалена категория: ${category.name}")
                viewModel.deleteCategory(category)
                Toast.makeText(requireContext(), "Категория удалена", Toast.LENGTH_SHORT).show()
            }
        )

        binding.recyclerCategories.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = categoryAdapter
        }
    }

    private fun setupListeners() {
        binding.btnAddCategory.setOnClickListener {
            addCategory()
        }
    }

    private fun addCategory() {
        val categoryName = binding.etCategoryName.text.toString().trim()

        if (categoryName.isEmpty()) {
            Toast.makeText(requireContext(), "Пожалуйста, введите название", Toast.LENGTH_SHORT).show()
            return
        }

        lifecycleScope.launch {
            try {
                val color = colors[currentColorIndex % colors.size]
                currentColorIndex++
                viewModel.addCategory(categoryName, color)
                Timber.d("Категория сохранена: $categoryName")
                binding.etCategoryName.text?.clear()
                Toast.makeText(requireContext(), "Категория создана!", Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                Timber.e(e, "Ошибка при сохранении")
                Toast.makeText(requireContext(), "Ошибка: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun observeCategories() {
        lifecycleScope.launch {
            viewModel.allCategories.collect { categories ->
                categoryAdapter.submitList(categories)
                Timber.d("Обновлены категории: ${categories.size}")
            }
        }
    }
}
