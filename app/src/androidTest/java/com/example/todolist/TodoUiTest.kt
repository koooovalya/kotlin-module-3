package com.example.todolist

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.state.ToggleableState
import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTest {
    @get:Rule val rule = createAndroidComposeRule<MainActivity>()

    private fun waitForVisibleTag(tag: String) {
        rule.waitUntil(timeoutMillis = 10_000) {
            runCatching {
                rule.onNodeWithTag(tag).assertIsDisplayed()
                true
            }.getOrDefault(false)
        }
    }

    @Before
    fun openList() {
        rule.onNodeWithTag("open_todos").performClick()
        rule.waitUntil(timeoutMillis = 10_000) {
            rule.onAllNodesWithTag("todo_1").fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun displaysAllThreeTasksFromJson() {
        for ((id, title) in listOf(1 to "Купить молоко", 2 to "Позвонить маме",
            3 to "Сделать ДЗ по Android")) {
            rule.onNodeWithTag("todo_$id").assertIsDisplayed()
                .assert(hasText(title))
        }
    }

    @Test
    fun checkboxSwitchesTaskStatus() {
        val checkbox = rule.onNodeWithTag("todo_checkbox_1", useUnmergedTree = true)
        val before = checkbox.fetchSemanticsNode().config[SemanticsProperties.ToggleableState]
        checkbox.performClick()
        rule.waitUntil(timeoutMillis = 5_000) {
            checkbox.fetchSemanticsNode().config[SemanticsProperties.ToggleableState] != before
        }
        if (before == ToggleableState.Off) checkbox.assertIsOn() else checkbox.assertIsOff()
        // Проверяем, что изменились общие данные, а не только вид галочки.
        rule.onNodeWithTag("todo_1").performClick()
        rule.onNodeWithText(if (before == ToggleableState.Off) "Выполнено" else "Не выполнено")
            .assertIsDisplayed()
        rule.onNodeWithTag("detail_toggle").performClick() // Возвращаем исходный статус.
        rule.onNodeWithTag("nav_back").performClick()
        if (before == ToggleableState.Off) checkbox.assertIsOff() else checkbox.assertIsOn()
    }

    @Test
    fun navigationListToDetailAndBackToList() {
        rule.onNodeWithTag("todo_1").performClick()
        waitForVisibleTag("todo_detail_screen")
        rule.onNodeWithTag("todo_detail_screen").assertIsDisplayed()
            .assert(hasAnyDescendant(hasText("Купить молоко")))
        rule.onNodeWithTag("nav_back").performClick()
        waitForVisibleTag("todo_list_screen")
        rule.onNodeWithTag("todo_list_screen").assertIsDisplayed()
        rule.onNodeWithTag("todo_1").assertIsDisplayed()
    }
}
