package com.example.kotlin_module_3.todolist.domain.usecase

import com.example.kotlin_module_3.todolist.domain.model.TodoItem
import com.example.kotlin_module_3.todolist.domain.repository.TodoRepository

class GetTodosUseCase(
    private val repository: TodoRepository
) {
    suspend operator fun invoke(): List<TodoItem> = repository.getTodos()
}