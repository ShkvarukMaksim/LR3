package com.example.lr3.ui.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import com.example.lr3.data.Project

class ProjectsViewModel : ViewModel() {

    // Створюємо початковий список проєктів, який відобразиться при запуску
    private val _projects = MutableStateFlow<List<Project>>(
        listOf(
            Project(1, "Мобільний додаток", "iOS/Android розробка", 0.75f),
            Project(2, "Веб-сайт", "Корпоративний сайт", 0.40f),
            Project(3, "База даних", "Дизайн та реалізація", 0.10f)
        )
    )
    val projects: StateFlow<List<Project>> = _projects.asStateFlow()

    // Лічильник для ID нових проєктів (починаємо з 4, бо 1, 2, 3 вже зайняті вище)
    private var currentId = 4

    // Функція для додавання нового проєкту
    fun addProject(name: String, description: String) {
        if (name.isBlank()) return // Якщо назва порожня — нічого не робимо
        val newProject = Project(
            id = currentId++,
            name = name,
            description = description,
            progress = 0.0f // Новий проєкт завжди починається з 0%
        )
        _projects.value = _projects.value + newProject
    }

    // Функція для зміни прогресу за допомогою Слайдера
    fun updateProgress(id: Int, progress: Float) {
        _projects.value = _projects.value.map {
            if (it.id == id) it.copy(progress = progress) else it
        }
    }

    // Функція для видалення проєкту зі списку
    fun deleteProject(id: Int) {
        _projects.value = _projects.value.filter { it.id != id }
    }
}