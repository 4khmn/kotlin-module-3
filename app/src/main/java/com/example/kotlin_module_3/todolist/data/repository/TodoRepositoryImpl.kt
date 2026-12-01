package com.example.kotlin_module_3.todolist.data.repository

import com.example.kotlin_module_3.todolist.data.local.TodoJsonDataSource
import com.example.kotlin_module_3.todolist.data.model.toDomain
import com.example.kotlin_module_3.todolist.domain.model.TodoItem
import com.example.kotlin_module_3.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

class TodoRepositoryImpl(
    private val dataSource: TodoJsonDataSource
) : TodoRepository {

    private val mutex = Mutex()
    private var cachedTodos: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> = mutex.withLock {
        val current = cachedTodos ?: dataSource.getTodos().map { it.toDomain() }.toMutableList().also {
            cachedTodos = it
        }
        return current.toList()
    }

    override suspend fun toggleTodo(id: Int): Unit = mutex.withLock {
        val current = getTodosUnlocked()
        val index = current.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = current[index]
            current[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }

    private fun getTodosUnlocked(): MutableList<TodoItem> {
        return cachedTodos ?: dataSource.getTodos().map { it.toDomain() }.toMutableList().also {
            cachedTodos = it
        }
    }
}