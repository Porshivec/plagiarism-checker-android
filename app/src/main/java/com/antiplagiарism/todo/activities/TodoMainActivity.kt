package com.antiplagiарism.todo.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.antiplagiарism.todo.R
import com.antiplagiарism.todo.databinding.ActivityTodoMainBinding
import com.antiplagiарism.todo.fragments.CategoryFragment
import com.antiplagiарism.todo.fragments.StatisticsFragment
import com.antiplagiарism.todo.fragments.TaskCreateFragment
import com.antiplagiарism.todo.fragments.TaskListFragment
import timber.log.Timber

class TodoMainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityTodoMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityTodoMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Timber.d("TodoMainActivity: onCreate")

        // Настройка Toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.apply {
            title = "📝 To-Do List"
            setDisplayShowTitleEnabled(true)
        }

        // Загрузка начального фрагмента
        if (savedInstanceState == null) {
            loadFragment(TaskListFragment())
        }

        // Навигация по дному меню
        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_tasks -> {
                    Timber.d("Навигация: Задачи")
                    loadFragment(TaskListFragment())
                    true
                }
                R.id.nav_create -> {
                    Timber.d("Навигация: Создать")
                    loadFragment(TaskCreateFragment())
                    true
                }
                R.id.nav_categories -> {
                    Timber.d("Навигация: Категории")
                    loadFragment(CategoryFragment())
                    true
                }
                R.id.nav_statistics -> {
                    Timber.d("Навигация: Статистика")
                    loadFragment(StatisticsFragment())
                    true
                }
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}
