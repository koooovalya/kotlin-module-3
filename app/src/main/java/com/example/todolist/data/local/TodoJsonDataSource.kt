package com.example.todolist.data.local

import android.content.Context
import com.example.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class TodoJsonDataSource(context: Context) : TodoDataSource {
    private val appContext = context.applicationContext
    private val gson = Gson()

    override suspend fun load(): List<TodoItemDto> = withContext(Dispatchers.IO) {
        val json = appContext.assets.open("todos.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        val items: List<TodoItemDto> = requireNotNull(gson.fromJson(json, type))
        require(items.map { it.id }.distinct().size == items.size) { "Повторяющиеся id задач" }
        items
    }
}
