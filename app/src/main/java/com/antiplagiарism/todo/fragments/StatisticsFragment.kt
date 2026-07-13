package com.antiplagiарism.todo.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.antiplagiарism.todo.database.AppDatabase
import com.antiplagiарism.todo.databinding.FragmentStatisticsBinding
import com.antiplagiарism.todo.di.DatabaseModule
import com.antiplagiарism.todo.repository.TaskRepository
import com.antiplagiарism.todo.viewmodel.StatisticsViewModel
import kotlinx.coroutines.launch
import timber.log.Timber

class StatisticsFragment : Fragment() {

    private lateinit var binding: FragmentStatisticsBinding
    private lateinit var viewModel: StatisticsViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentStatisticsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Инициализация
        setupDatabase()
        observeStatistics()
    }

    private fun setupDatabase() {
        val database = DatabaseModule.provideDatabase(requireContext())
        val repository = DatabaseModule.provideTaskRepository(database)
        viewModel = StatisticsViewModel(repository)
    }

    private fun observeStatistics() {
        lifecycleScope.launch {
            // Наблюдаем все статистики
            launch {
                viewModel.totalTasks.collect { total ->
                    binding.tvTotalTasks.text = total.toString()
                    Timber.d("Всего задач: $total")
                }
            }

            launch {
                viewModel.completedTasks.collect { completed ->
                    binding.tvCompletedTasks.text = completed.toString()
                    updateCompletionPercentage()
                    Timber.d("Завершенных задач: $completed")
                }
            }

            launch {
                viewModel.highPriorityTasks.collect { high ->
                    binding.tvHighPriority.text = high.toString()
                }
            }

            launch {
                viewModel.mediumPriorityTasks.collect { medium ->
                    binding.tvMediumPriority.text = medium.toString()
                }
            }

            launch {
                viewModel.lowPriorityTasks.collect { low ->
                    binding.tvLowPriority.text = low.toString()
                }
            }
        }
    }

    private fun updateCompletionPercentage() {
        val total = binding.tvTotalTasks.text.toString().toIntOrNull() ?: 0
        val completed = binding.tvCompletedTasks.text.toString().toIntOrNull() ?: 0
        val percentage = viewModel.getCompletionPercentage(total, completed)
        binding.tvCompletionPercent.text = "$percentage%"
        Timber.d("Процент выполнения: $percentage%")
    }
}
