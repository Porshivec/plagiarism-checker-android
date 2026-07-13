# To-Do List App with Local Storage

📝 Приложение для управления задачами с локальным хранилищем данных

## 🎯 Функциональность

✅ **Управление задачами**
- Создание новых задач
- Редактирование существующих задач
- Удаление задач
- Отметить задачу как выполненную
- Сортировка и фильтрация

✅ **Локальное хранилище**
- Room Database для сохранения задач
- Автоматическое сохранение
- Синхронизация в реальном времени
- Восстановление данных при перезагрузке

✅ **Категории**
- Создание категорий
- Группировка задач по категориям
- Цветовое обозначение

✅ **Приоритеты**
- Высокий, средний, низкий приоритет
- Сортировка по приоритету
- Визуальное обозначение

✅ **Дополнительно**
- Поиск по названию задачи
- Статистика выполнения
- Напоминания (в будущем)
- Экспорт/импорт данных

## 📱 Технологический стек

- **Язык**: Kotlin
- **Framework**: Android SDK 34
- **Архитектура**: MVVM + Repository Pattern
- **БД**: Room Database
- **Асинхронность**: Kotlin Coroutines, Flow
- **UI**: Material Design 3
- **Навигация**: Navigation Component
- **DI**: Hilt (Dependency Injection)

## 📦 Требования

- Android 8.0 (API 26) и выше
- Java 11+
- Gradle 7.0+

## 🚀 Быстрый старт

### 1. Клонирование
```bash
git clone https://github.com/Porshivec/plagiarism-checker-android.git
cd plagiarism-checker-android
git checkout feature/todo-app
```

### 2. Открытие в Android Studio
- Откройте папку проекта
- Дождитесь синхронизации Gradle
- Выберите app конфигурацию

### 3. Запуск приложения
- Нажмите Run (Shift + F10)
- Выберите эмулятор или устройство
- Приложение готово к использованию!

## 🏗️ Структура проекта (TODO App)

```
app/
├── src/main/
│   ├── java/com/antiplagiарism/todo/
│   │   ├── activities/
│   │   │   ├── MainActivity.kt              # Главная активность
│   │   │   └── TaskDetailActivity.kt        # Детали задачи
│   │   ├── fragments/
│   │   │   ├── TaskListFragment.kt          # Список задач
│   │   │   ├── TaskCreateFragment.kt        # Создание задачи
│   │   │   ├── CategoryFragment.kt          # Категории
│   │   │   └── StatisticsFragment.kt        # Статистика
│   │   ├── database/
│   │   │   ├── TaskEntity.kt                # Модель задачи
│   │   │   ├── CategoryEntity.kt            # Модель категории
│   │   │   ├── TaskDao.kt                   # DAO для задач
│   │   │   ├── CategoryDao.kt               # DAO для категорий
│   │   │   └── AppDatabase.kt               # Room Database
│   │   ├── repository/
│   │   │   ├── TaskRepository.kt            # Репозиторий задач
│   │   │   └── CategoryRepository.kt        # Репозиторий категорий
│   │   ├── viewmodel/
│   │   │   ├── TaskListViewModel.kt         # ViewModel для списка
│   │   │   ├── TaskDetailViewModel.kt       # ViewModel для деталей
│   │   │   └── CategoryViewModel.kt         # ViewModel для категорий
│   │   ├── adapter/
│   │   │   ├── TaskAdapter.kt               # Адаптер списка задач
│   │   │   └── CategoryAdapter.kt           # Адаптер категорий
│   │   ├── di/
│   │   │   └── DatabaseModule.kt            # Hilt модули
│   │   └── utils/
│   │       ├── Constants.kt                 # Константы
│   │       └── Extensions.kt                # Расширения
│   ├── res/
│   │   ├── layout/
│   │   │   ├── activity_main.xml
│   │   │   ├── fragment_task_list.xml
│   │   │   ├── fragment_task_create.xml
│   │   │   ├── fragment_category.xml
│   │   │   ├── fragment_statistics.xml
│   │   │   ├── item_task.xml
│   │   │   └── item_category.xml
│   │   ├── drawable/
│   │   │   └── ic_*.xml                    # Иконки
│   │   └── values/
│   │       ├── strings.xml
│   │       ├── colors.xml
│   │       └── themes.xml
│   └── AndroidManifest.xml
├── build.gradle
└── proguard-rules.pro
```

## 📊 Модель данных

### TaskEntity
```kotlin
@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val categoryId: Int,
    val priority: Int,        // 1 (Low), 2 (Medium), 3 (High)
    val isCompleted: Boolean = false,
    val dueDate: Long? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
```

### CategoryEntity
```kotlin
@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val color: String,        // HEX color
    val createdAt: Long = System.currentTimeMillis()
)
```

## 🎨 Основные экраны

1. **Главный экран** - список всех задач с поиском и фильтром
2. **Экран создания** - форма для добавления новой задачи
3. **Экран деталей** - полная информация о задаче
4. **Категории** - управление категориями
5. **Статистика** - статистика выполнения

## 🔄 Жизненный цикл задачи

```
Создание → Редактирование → Выполнение → Архивирование → Удаление
```

## 💾 Локальное хранилище

Все данные сохраняются в Room Database на устройстве:
- Таблица `tasks` - все задачи
- Таблица `categories` - все категории
- Индексы для быстрого поиска
- Миграции для обновлений версий

## 🔍 Поиск и фильтрация

- **Поиск** - по названию и описанию задачи
- **Фильтр по категории** - отобразить задачи определённой категории
- **Фильтр по приоритету** - показать только важные задачи
- **Фильтр по статусу** - выполненные/невыполненные

## 📈 Статистика

- Всего задач
- Выполненных задач
- Процент выполнения
- Задачи по приоритету
- График по дням

## 🛠️ Расширение функционала

Легко добавить:
- Напоминания (AlarmManager)
- Экспорт в CSV/PDF
- Синхронизация с облаком (Firebase)
- Совместные задачи
- Повторяющиеся задачи

## 📝 Примеры использования

### Получение всех задач
```kotlin
val tasks = taskRepository.getAllTasks()
```

### Создание новой задачи
```kotlin
val task = TaskEntity(
    title = "Купить продукты",
    description = "Молоко, хлеб, яйца",
    categoryId = 1,
    priority = 2,
    dueDate = System.currentTimeMillis() + 86400000 // +1 день
)
taskRepository.insertTask(task)
```

### Обновление задачи
```kotlin
val updatedTask = task.copy(isCompleted = true)
taskRepository.updateTask(updatedTask)
```

### Удаление задачи
```kotlin
taskRepository.deleteTask(task)
```

### Поиск задач
```kotlin
val results = taskRepository.searchTasks("продукты")
```

## 🧪 Тестирование

```bash
./gradlew test              # Unit тесты
./gradlew connectedAndroidTest  # Instrumented тесты
```

## 🐛 Решение проблем

### Проблема: "Database is locked"
**Решение**: Убедитесь, что используется одна instance database

### Проблема: "Migration failed"
**Решение**: Удалите приложение и пересоздайте БД

### Проблема: "Data not saved"
**Решение**: Проверьте наличие разрешения WRITE_EXTERNAL_STORAGE

## 📚 Документация

- [Room Database Guide](https://developer.android.com/training/data-storage/room)
- [ViewModel Documentation](https://developer.android.com/topic/libraries/architecture/viewmodel)
- [Kotlin Coroutines](https://kotlinlang.org/docs/coroutines-overview.html)

## 📄 Лицензия

MIT License - см. [LICENSE](LICENSE) файл

## 👨‍💻 Автор

[Porshivec](https://github.com/Porshivec)

## 🚀 Версия

- **Текущая**: 1.0.0
- **Статус**: В разработке

## 📞 Поддержка

Если у вас есть вопросы, создайте Issue на GitHub.

---

**Спасибо за использование приложения!** 🙏
