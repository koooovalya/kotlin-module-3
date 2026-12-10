package com.example.todolist.presentation.ui.screen

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.todolist.R

data class HabitCard(val title: String, val description: String, @DrawableRes val imageResource: Int)

val habitCards = listOf(
    HabitCard("Начни с малого", "Выбери одно дело, которое можешь завершить сегодня.", R.drawable.card_check),
    HabitCard("Сделай паузу", "Пять минут отдыха помогают вернуться к работе.", R.drawable.card_leaf),
    HabitCard("Оставайся на связи", "Найди время для разговора с близкими.", R.drawable.card_phone),
    HabitCard("Узнай новое", "Одна страница, одна идея, один небольшой шаг.", R.drawable.card_book),
    HabitCard("Убери лишнее", "Запиши задачи и освободи внимание.", R.drawable.card_check),
    HabitCard("Прогуляйся", "Небольшая прогулка меняет настроение дня.", R.drawable.card_leaf),
    HabitCard("Скажи спасибо", "Замечай людей, которые делают твою жизнь лучше.", R.drawable.card_phone),
    HabitCard("Подведи итоги", "Вспомни, что сегодня получилось.", R.drawable.card_book),
)

@Composable
fun GalleryScreen() {
    LazyColumn(contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        items(habitCards, key = { it.title }) { item ->
            Card(Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium) {
                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Image(painterResource(item.imageResource), contentDescription = null,
                        modifier = Modifier.size(72.dp))
                    Column(Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(item.title, style = MaterialTheme.typography.titleMedium)
                        Text(item.description, style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}
