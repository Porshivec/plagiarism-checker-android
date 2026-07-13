package com.antiplagiарism.todo.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.antiplagiарism.todo.adapter.TaskAdapter
import com.antiplagiарism.todo.database.AppDatabase
import com.antiplagiарism.todo.databinding.FragmentTaskListBinding
import com.antiplagiарism.todo.di.DatabaseModule
import com.antiplagiарism.todo.repository.TaskRepository
import com.antiplagiарism.todo.viewmodel.TaskListViewModel
import kotlinx.coroutines.launch
import timber.log.Timber

class TaskListFragment : Fragment() {

    private lateinit var binding: FragmentTaskListBinding
    private lateinit var viewModel: TaskListViewModel
    private lateinit var taskAdapter: TaskAdapter
    private var currentFilter = FilterType.ALL

    enum class FilterType {
        ALL, ACTIVE, COMPLETED
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTaskListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Инициализация
        setupDatabase()
        setupRecyclerView()
        setupListeners()
        observeData()
    }

    private fun setupDatabase() {
        val database = DatabaseModule.provideDatabase(requireContext())
        val repository = DatabaseModule.provideTaskRepository(database)
        viewModel = TaskListViewModel(repository)
    }

    private fun setupRecyclerView() {
        taskAdapter = TaskAdapter(
            onTaskClick = { task ->
                Timber.d("Нажата задача: ${task.title}")
            },
            onTaskToggle = { task ->
                Timber.d("Тоггл задачи: ${task.title} -> ${!task.isCompleted}")
                viewModel.updateTask(task)
            },
            onTaskDelete = { task ->
                Timber.d("Отфильтровано")
                viewModel.deleteTask(task)
            }
        )

        binding.recyclerTasks.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = taskAdapter
        }
    }

    private fun setupListeners() {
        // Кнопки фильтра
        binding.btnAll.setOnClickListener {
            currentFilter = FilterType.ALL
            Timber.d("Фильтр: Все")
            updateTaskList()
        }

        binding.btnActive.setOnClickListener {
            currentFilter = FilterType.ACTIVE
            Timber.d("Фильтр: Активные")
            updateTaskList()
        }

        binding.btnCompleted.setOnClickListener {
            currentFilter = FilterType.COMPLETED
            Timber.d("Фильтр: Завершенные")
            updateTaskList()
        }

        // Поиск
        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrEmpty()) {
                    updateTaskList()
                } else {
                    lifecycleScope.launch {
                        val results = viewModel.searchTasks(newText).value
                        taskAdapter.submitList(results)
                    }
                }
                return true
            }
        })

        // FAB для добавления задачи
        binding.fabAddTask.setOnClickListener {
            Timber.d("Нажата FAB: адд таск")
            // TODO: Открыть фрагмент создания
        }
    }

    private fun observeData() {
        lifecycleScope.launch {
            when (currentFilter) {
                FilterType.ALL -> {
                    viewModel.allTasks.collect { tasks ->
                        taskAdapter.submitList(tasks)
                        Timber.d("Обновлен список всех задач: ${tasks.size}")
                    }
                }
                FilterType.ACTIVE -> {
                    viewModel.activeTasks.collect { tasks ->
                        taskAdapter.submitList(tasks)
                    }
                }
                FilterType.COMPLETED -> {
                    viewModel.completedTasks.collect { tasks ->
                        taskAdapter.submitList(tasks)
                    }
                }
            }
        }
    }

    private fun updateTaskList() {
        lifecycleScope.launch {
            when (currentFilter) {
                FilterType.ALL -> {
                    viewModel.allTasks.collect { tasks ->
                        taskAdapter.submitList(tasks)
                    }
                }
                FilterType.ACTIVE -> {
                    viewModel.activeTasks.collect { tasks ->
                        taskAdapter.submitList(tasks)
                    }
                }
                FilterType.COMPLETED -> {
                    viewModel.completedTasks.collect { tasks ->
                        taskAdapter.submitList(tasks)
                    }
                }
            }
        }
    }
}
