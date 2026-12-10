package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.presentation.ui.component.TodoItemCard
import com.example.todolist.presentation.viewmodel.TodoUiState

@Composable
private fun StateContent(state: TodoUiState, onRetry: () -> Unit,
    content: @Composable (List<TodoItem>) -> Unit) {
    when (state) {
        TodoUiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        is TodoUiState.Error -> Column(Modifier.padding(24.dp)) {
            Text(state.message)
            Button(onClick = onRetry) { Text("Повторить") }
        }
        is TodoUiState.Content -> content(state.items)
    }
}

@Composable
fun TodoListScreen(state: TodoUiState, widthClass: WindowWidthSizeClass,
    onToggle: (Int) -> Unit, onRetry: () -> Unit, onOpen: (Int) -> Unit) {
    StateContent(state, onRetry) { items ->
        when (widthClass) {
            WindowWidthSizeClass.Compact -> {
                Box(Modifier.fillMaxSize().testTag("compact_layout")) {
                    TaskList(items, onToggle, onOpen, Modifier.fillMaxSize())
                }
            }
            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
                Row(Modifier.fillMaxSize().padding(horizontal = 12.dp).testTag("wide_layout")) {
                    TaskList(items, onToggle, onOpen, Modifier.weight(1f))
                    VerticalDivider()
                    Box(Modifier.weight(1f)) {
                        items.firstOrNull()?.let { TodoDetailContent(it, onToggle) }
                    }
                }
            }
            else -> TaskList(items, onToggle, onOpen, Modifier.fillMaxSize())
        }
    }
}

@Composable
private fun TaskList(items: List<TodoItem>, onToggle: (Int) -> Unit,
    onOpen: (Int) -> Unit, modifier: Modifier) {
    LazyColumn(modifier.testTag("todo_list_screen"), contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Text("Сфокусируйся на главном", style = MaterialTheme.typography.headlineSmall)
            Spacer(Modifier.height(8.dp))
            Text("Выполнено ${items.count { it.isCompleted }} из ${items.size}",
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Spacer(Modifier.height(8.dp))
        }
        if (items.isEmpty()) item { Text("Задач пока нет") }
        items(items, key = { it.id }) { TodoItemCard(it, onToggle, onOpen) }
    }
}

@Composable
fun TodoDetailScreen(state: TodoUiState, id: Int, widthClass: WindowWidthSizeClass,
    onToggle: (Int) -> Unit, onRetry: () -> Unit, onOpen: (Int) -> Unit) {
    StateContent(state, onRetry) { items ->
        val item = items.find { it.id == id }
        if (item == null) Text("Задача не найдена", Modifier.padding(24.dp))
        else when (widthClass) {
            WindowWidthSizeClass.Medium, WindowWidthSizeClass.Expanded -> {
                Row(Modifier.fillMaxSize().padding(horizontal = 12.dp).testTag("wide_layout")) {
                    TaskList(items, onToggle, onOpen, Modifier.weight(1f))
                    VerticalDivider()
                    Box(Modifier.weight(1f)) {
                        TodoDetailContent(item, onToggle, Modifier.testTag("todo_detail_screen"))
                    }
                }
            }
            else -> TodoDetailContent(item, onToggle, Modifier.testTag("todo_detail_screen"))
        }
    }
}

@Composable
private fun TodoDetailContent(item: TodoItem, onToggle: (Int) -> Unit, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)) {
        Text("ЗАДАЧА ${item.id.toString().padStart(2, '0')}",
            style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
        Text(item.title, style = MaterialTheme.typography.headlineMedium)
        Text(item.description, style = MaterialTheme.typography.bodyLarge)
        Surface(color = if (item.isCompleted) MaterialTheme.colorScheme.secondaryContainer
            else MaterialTheme.colorScheme.tertiaryContainer, shape = MaterialTheme.shapes.small) {
            Text(if (item.isCompleted) "Выполнено" else "Не выполнено", Modifier.padding(12.dp))
        }
        Button(onClick = { onToggle(item.id) }, modifier = Modifier.testTag("detail_toggle")) {
            Text(if (item.isCompleted) "Вернуть в работу" else "Отметить выполненной")
        }
    }
}
