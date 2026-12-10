package com.example.todolist

import android.app.Application
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase

class Module3Application : Application() {
    val container by lazy { AppContainer(this) }
}

class AppContainer(application: Application) {
    private val repository = TodoRepositoryImpl(TodoJsonDataSource(application))
    val getTodos = GetTodosUseCase(repository)
    val toggleTodo = ToggleTodoUseCase(repository)
}
