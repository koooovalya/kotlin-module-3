package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp

@Composable
fun HomeScreen(count: Int, onIncrement: () -> Unit, onReset: () -> Unit,
    onTodos: () -> Unit, onDetails: () -> Unit, onGallery: () -> Unit) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Освободи место\nдля важного", style = MaterialTheme.typography.headlineLarge)
        Text("Собери важные дела в одном месте.",
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Button(onClick = onTodos, modifier = Modifier.fillMaxWidth().testTag("open_todos")) {
            Text("Мои задачи")
        }
        Card(shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)) {
            Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Маленькие шаги", style = MaterialTheme.typography.titleLarge)
                Text("Одно завершённое дело — ещё один шаг.")
                Text(count.toString(), style = MaterialTheme.typography.displayMedium,
                    modifier = Modifier.testTag("counter_value"))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Button(onClick = onIncrement, modifier = Modifier.testTag("counter_increment")) {
                        Text("Ещё шаг +1")
                    }
                    TextButton(onClick = onReset) { Text("Сбросить") }
                }
            }
        }
        OutlinedButton(onClick = onGallery, modifier = Modifier.fillMaxWidth()) {
            Text("Небольшие привычки")
        }
        TextButton(onClick = onDetails, modifier = Modifier.fillMaxWidth().testTag("open_details")) {
            Text("Подробнее о приложении")
        }
    }
}

@Composable
fun AboutScreen() {
    Column(Modifier.fillMaxSize().padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Каждому делу — своё время", style = MaterialTheme.typography.headlineMedium)
        Text("Открой список, выбери задачу и отметь её выполнение. Подробности всегда рядом.")
        Text("Мой день", style = MaterialTheme.typography.titleLarge)
        Text("Учебное приложение по модулю 3\nКоваль Яна Сергеевна, ИКБО-68-24",
            color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
