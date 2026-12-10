package com.example.todolist.data.local

import com.example.todolist.data.model.TodoItemDto

fun interface TodoDataSource {
    suspend fun load(): List<TodoItemDto>
}
