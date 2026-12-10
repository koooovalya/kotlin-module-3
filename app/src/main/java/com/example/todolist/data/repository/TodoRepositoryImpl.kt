package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.toDomain
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

/** Один экземпляр на приложение: JSON читается один раз, изменения хранятся в памяти. */
class TodoRepositoryImpl(private val dataSource: TodoDataSource) : TodoRepository {
    private val mutex = Mutex()
    private var cache: List<TodoItem>? = null

    private suspend fun loadIfNeeded(): List<TodoItem> {
        return cache ?: dataSource.load().map { it.toDomain() }.also { cache = it }
    }

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        loadIfNeeded().toList()
    }

    override suspend fun toggleTodo(id: Int): Unit = mutex.withLock {
        val current = loadIfNeeded()
        require(current.any { it.id == id }) { "Задача $id не найдена" }
        cache = current.map { item ->
            if (item.id == id) item.copy(isCompleted = !item.isCompleted) else item
        }
    }
}
