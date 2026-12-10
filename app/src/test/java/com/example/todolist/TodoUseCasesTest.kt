package com.example.todolist

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Test

class TodoUseCasesTest {
    // Используем production-репозиторий и тот же JSON, который поставляется приложению.
    private fun repository() = TodoRepositoryImpl(TodoDataSource {
        val json = checkNotNull(javaClass.getResourceAsStream("/todos.json"))
            .bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        Gson().fromJson<List<TodoItemDto>>(json, type)
    })

    @Test
    fun getTodosUseCaseReturnsThreeTasksFromJson() = runTest {
        val items = GetTodosUseCase(repository())()
        assertEquals(3, items.size)
        assertEquals(listOf(1, 2, 3), items.map { it.id })
        assertEquals("Купить молоко", items[0].title)
        assertEquals("Позвонить маме", items[1].title)
        assertEquals("Сделать ДЗ по Android", items[2].title)
    }

    @Test
    fun toggleTodoChangesIsCompletedAndPreservesOtherTasks() = runTest {
        val repository = repository()
        val get = GetTodosUseCase(repository)
        val toggle = ToggleTodoUseCase(repository)
        val before = get()
        assertFalse(before.first { it.id == 1 }.isCompleted)
        toggle(1)
        val after = get()
        assertTrue(after.first { it.id == 1 }.isCompleted)
        assertEquals(before.filter { it.id != 1 }, after.filter { it.id != 1 })
        toggle(1)
        assertFalse(get().first { it.id == 1 }.isCompleted)
    }
}
