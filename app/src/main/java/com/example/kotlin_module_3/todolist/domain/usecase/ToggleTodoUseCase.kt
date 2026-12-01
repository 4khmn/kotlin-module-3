package com.example.kotlin_module_3.todolist.domain.usecase

import com.example.kotlin_module_3.todolist.domain.repository.TodoRepository

class ToggleTodoUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(id: Int) = repository.toggleTodo(id)
}