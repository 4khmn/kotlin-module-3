package com.example.kotlin_module_3.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.kotlin_module_3.todolist.presentation.viewmodel.TodoUiState
import com.example.kotlin_module_3.todolist.presentation.viewmodel.TodoViewModel

@Composable
fun TodoDetailScreen(
    todoId: Int,
    viewModel: TodoViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val todo = (uiState as? TodoUiState.Success)?.todos?.find { it.id == todoId }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(onClick = onBackClick) {
            Text(text = "Назад")
        }
        Spacer(modifier = Modifier.height(16.dp))
        if (todo == null) {
            Text(text = "Задача не найдена", style = MaterialTheme.typography.titleMedium)
        } else {
            Text(text = todo.title, style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = todo.description, style = MaterialTheme.typography.bodyLarge)
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (todo.isCompleted) "Выполнено" else "Не выполнено",
                style = MaterialTheme.typography.titleSmall
            )
        }
    }
}