package com.example.kotlin_module_3.todolist.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.kotlin_module_3.todolist.domain.model.TodoItem
import com.example.kotlin_module_3.todolist.domain.usecase.GetTodosUseCase
import com.example.kotlin_module_3.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface TodoUiState {
    data object Loading : TodoUiState
    data class Success(val todos: List<TodoItem>) : TodoUiState
    data class Error(val message: String) : TodoUiState
}

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<TodoUiState>(TodoUiState.Loading)
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        loadTodos()
    }

    fun loadTodos() {
        viewModelScope.launch {
            _uiState.value = TodoUiState.Loading
            runCatching { getTodosUseCase() }
                .onSuccess { todos -> _uiState.value = TodoUiState.Success(todos) }
                .onFailure { error ->
                    _uiState.value = TodoUiState.Error(error.message ?: "Ошибка загрузки задач")
                }
        }
    }

    fun toggleTodo(id: Int) {
        viewModelScope.launch {
            runCatching {
                toggleTodoUseCase(id)
                getTodosUseCase()
            }.onSuccess { updated ->
                _uiState.value = TodoUiState.Success(updated)
            }.onFailure { error ->
                _uiState.value = TodoUiState.Error(error.message ?: "Ошибка обновления задачи")
            }
        }
    }

    companion object {
        fun factory(
            getTodosUseCase: GetTodosUseCase,
            toggleTodoUseCase: ToggleTodoUseCase
        ): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return TodoViewModel(getTodosUseCase, toggleTodoUseCase) as T
            }
        }
    }
}