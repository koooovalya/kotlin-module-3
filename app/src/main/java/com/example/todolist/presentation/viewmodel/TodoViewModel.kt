package com.example.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todolist.AppContainer
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Content(val items: List<TodoItem>) : TodoUiState
    data class Error(val message: String) : TodoUiState
}

class TodoViewModel(
    private val getTodos: GetTodosUseCase,
    private val toggleTodo: ToggleTodoUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val state = _state.asStateFlow()

    init { reload() }

    fun reload() {
        viewModelScope.launch {
            _state.value = TodoUiState.Loading
            execute { _state.value = TodoUiState.Content(getTodos()) }
        }
    }

    fun toggle(id: Int) {
        viewModelScope.launch {
            execute {
                toggleTodo(id)
                _state.value = TodoUiState.Content(getTodos())
            }
        }
    }

    private suspend fun execute(action: suspend () -> Unit) {
        try { action() }
        catch (e: CancellationException) { throw e }
        catch (e: Exception) {
            _state.value = TodoUiState.Error(e.message ?: "Не удалось загрузить задачи")
        }
    }

    class Factory(private val container: AppContainer) : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            require(modelClass.isAssignableFrom(TodoViewModel::class.java))
            return TodoViewModel(container.getTodos, container.toggleTodo) as T
        }
    }
}
