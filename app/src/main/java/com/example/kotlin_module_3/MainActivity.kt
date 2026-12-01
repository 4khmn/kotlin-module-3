package com.example.kotlin_module_3

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.kotlin_module_3.todolist.data.local.TodoJsonDataSource
import com.example.kotlin_module_3.todolist.data.repository.TodoRepositoryImpl
import com.example.kotlin_module_3.todolist.domain.usecase.GetTodosUseCase
import com.example.kotlin_module_3.todolist.domain.usecase.ToggleTodoUseCase
import com.example.kotlin_module_3.todolist.navigation.TodoNavGraph
import com.example.kotlin_module_3.todolist.presentation.viewmodel.TodoViewModel
import com.example.kotlin_module_3.ui.theme.AppTheme

class MainActivity : ComponentActivity() {

    companion object {
        private const val TAG = "MainActivityLifecycle"
    }

    private val todoViewModel: TodoViewModel by viewModels {
        val repository = TodoRepositoryImpl(TodoJsonDataSource(applicationContext))
        TodoViewModel.factory(
            getTodosUseCase = GetTodosUseCase(repository),
            toggleTodoUseCase = ToggleTodoUseCase(repository)
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG, "onCreate")

        setContent {
            AppTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TodoNavGraph(viewModel = todoViewModel)
                }
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}