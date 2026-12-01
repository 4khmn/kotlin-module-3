package com.example.kotlin_module_3.todolist.domain.repository

import com.example.kotlin_module_3.todolist.domain.model.TodoItem

interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}