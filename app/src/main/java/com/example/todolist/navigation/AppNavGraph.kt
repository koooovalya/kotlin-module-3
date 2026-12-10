package com.example.todolist.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.material3.windowsizeclass.WindowWidthSizeClass
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.todolist.presentation.ui.screen.*
import com.example.todolist.presentation.viewmodel.CounterViewModel
import com.example.todolist.presentation.viewmodel.TodoViewModel

object Routes {
    const val HOME = "Home"
    const val DETAILS = "Details"
    const val LIST = "List"
    const val DETAIL = "Detail/{todoId}"
    const val GALLERY = "Gallery"
    fun detail(id: Int) = "Detail/$id"
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Module3App(
    widthClass: WindowWidthSizeClass,
    counter: CounterViewModel,
    todos: TodoViewModel,
    onToggleTheme: () -> Unit,
) {
    val navController = rememberNavController()
    val entry by navController.currentBackStackEntryAsState()
    val route = entry?.destination?.route ?: Routes.HOME
    val state by todos.state.collectAsStateWithLifecycle()
    val title = when (route) {
        Routes.HOME -> "Мой день"
        Routes.DETAILS -> "О приложении"
        Routes.LIST -> "Мои задачи"
        Routes.GALLERY -> "Небольшие привычки"
        else -> "Детали задачи"
    }
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(title, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                navigationIcon = {
                    if (route != Routes.HOME) {
                        TextButton(
                            onClick = { navController.popBackStack() },
                            modifier = Modifier.testTag("nav_back"),
                        ) { Text("Назад") }
                    }
                },
                actions = { TextButton(onClick = onToggleTheme) { Text("Тема") } },
            )
        },
    ) { padding ->
        AppNavGraph(navController, widthClass, counter, state, todos::toggle, todos::reload,
            Modifier.padding(padding))
    }
}

@Composable
fun AppNavGraph(
    navController: NavHostController,
    widthClass: WindowWidthSizeClass,
    counter: CounterViewModel,
    state: com.example.todolist.presentation.viewmodel.TodoUiState,
    onToggle: (Int) -> Unit,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    NavHost(navController, startDestination = Routes.HOME, modifier = modifier) {
        composable(Routes.HOME) {
            HomeScreen(counter.count, counter::increment, counter::reset,
                onTodos = { navController.navigate(Routes.LIST) },
                onDetails = { navController.navigate(Routes.DETAILS) },
                onGallery = { navController.navigate(Routes.GALLERY) })
        }
        composable(Routes.DETAILS) { AboutScreen() }
        composable(Routes.GALLERY) { GalleryScreen() }
        composable(Routes.LIST) {
            TodoListScreen(state, widthClass, onToggle, onRetry) {
                navController.navigate(Routes.detail(it))
            }
        }
        composable(Routes.DETAIL,
            arguments = listOf(navArgument("todoId") { type = NavType.IntType })) { entry ->
            TodoDetailScreen(state, entry.arguments?.getInt("todoId") ?: -1, widthClass,
                onToggle, onRetry, onOpen = { id ->
                    navController.navigate(Routes.detail(id)) {
                        popUpTo(Routes.LIST)
                        launchSingleTop = true
                    }
                })
        }
    }
}
