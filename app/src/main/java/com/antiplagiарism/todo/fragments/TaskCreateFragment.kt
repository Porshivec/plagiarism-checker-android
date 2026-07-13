package com.antiplagiарism.todo.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.antiplagiарism.todo.database.AppDatabase
import com.antiplagiарism.todo.database.TaskEntity
import com.antiplagiарism.todo.databinding.FragmentTaskCreateBinding
import com.antiplagiарism.todo.di.DatabaseModule
import com.antiplagiарism.todo.repository.CategoryRepository
import com.antiplagiарism.todo.repository.TaskRepository
import com.antiplagiарism.todo.viewmodel.TaskDetailViewModel
import kotlinx.coroutines.launch
import timber.log.Timber

class TaskCreateFragment : Fragment() {

    private lateinit var binding: FragmentTaskCreateBinding
    private lateinit var viewModel: TaskDetailViewModel
    private lateinit var taskRepository: TaskRepository
    private lateinit var categoryRepository: CategoryRepository
    private var selectedCategoryId = 1

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTaskCreateBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Инициализация
        setupDatabase()
        setupCategorySpinner()
        setupListeners()
    }

    private fun setupDatabase() {
        val database = DatabaseModule.provideDatabase(requireContext())
        taskRepository = DatabaseModule.provideTaskRepository(database)
        categoryRepository = DatabaseModule.provideCategoryRepository(database)
        viewModel = TaskDetailViewModel(taskRepository)
    }

    private fun setupCategorySpinner() {
        lifecycleScope.launch {
            categoryRepository.getAllCategories().collect { categories ->
                val categoryNames = categories.map { it.name }
                val adapter = ArrayAdapter(
                    requireContext(),
                    android.R.layout.simple_spinner_item,
                    categoryNames
                )
                adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
                binding.spinnerCategory.adapter = adapter

                // Обработчик выбора
                binding.spinnerCategory.setOnItemSelectedListener(object : android.widget.AdapterView.OnItemSelectedListener {
                    override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                        if (position < categories.size) {
                            selectedCategoryId = categories[position].id
                            Timber.d("Выбрана категория: ${categories[position].name}")
                        }
                    }

                    override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
                })
            }
        }
    }

    private fun setupListeners() {
        // Кнопка Отмена
        binding.btnCancel.setOnClickListener {
            Timber.d("Отменена создание задачи")
            clearForm()
        }

        // Кнопка Сохранить
        binding.btnSave.setOnClickListener {
            saveTask()
        }
    }

    private fun saveTask() {
        val title = binding.etTitle.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()

        if (title.isEmpty()) {
            Toast.makeText(requireContext(), "Пожалуйста, введите название задачи", Toast.LENGTH_SHORT).show()
            return
        }

        val priority = when (binding.rgPriority.checkedRadioButtonId) {
            binding.rbLow.id -> 1
            binding.rbMedium.id -> 2
            binding.rbHigh.id -> 3
            else -> 2
        }

        lifecycleScope.launch {
            try {
                val task = TaskEntity(
                    title = title,
                    description = description,
                    categoryId = selectedCategoryId,
                    priority = priority
                )

                taskRepository.insertTask(task)
                Timber.d("Задача сохранена: $title")
                Toast.makeText(requireContext(), "Задача создана!", Toast.LENGTH_SHORT).show()
                clearForm()
            } catch (e: Exception) {
                Timber.e(e, "Ошибка при сохранении")
                Toast.makeText(requireContext(), "Ошибка: ${e.message}", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun clearForm() {
        binding.etTitle.text?.clear()
        binding.etDescription.text?.clear()
        binding.rbMedium.isChecked = true
    }
}
