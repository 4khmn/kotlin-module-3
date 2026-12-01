package com.example.kotlin_module_3.todolist.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.kotlin_module_3.todolist.presentation.ui.screen.TodoDetailScreen
import com.example.kotlin_module_3.todolist.presentation.ui.screen.TodoListScreen
import com.example.kotlin_module_3.todolist.presentation.viewmodel.TodoViewModel
import kotlinx.serialization.Serializable

@Serializable
object TodoListRoute

@Serializable
data class TodoDetailRoute(val todoId: Int)

@Composable
fun TodoNavGraph(
    viewModel: TodoViewModel,
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = TodoListRoute,
        modifier = modifier
    ) {
        composable<TodoListRoute> {
            TodoListScreen(
                viewModel = viewModel,
                onTodoClick = { id -> navController.navigate(TodoDetailRoute(id)) }
            )
        }
        composable<TodoDetailRoute> { backStackEntry ->
            val route: TodoDetailRoute = backStackEntry.toRoute()
            TodoDetailScreen(
                todoId = route.todoId,
                viewModel = viewModel,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}