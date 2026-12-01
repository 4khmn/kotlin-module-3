package com.example.kotlin_module_3.todolist

import com.example.kotlin_module_3.todolist.domain.model.TodoItem
import com.example.kotlin_module_3.todolist.domain.repository.TodoRepository
import com.example.kotlin_module_3.todolist.domain.usecase.GetTodosUseCase
import com.example.kotlin_module_3.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

private class FakeTodoRepository : TodoRepository {
    private val items = mutableListOf(
        TodoItem(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItem(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItem(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )

    override suspend fun getTodos(): List<TodoItem> = items.toList()

    override suspend fun toggleTodo(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if (index != -1) {
            val current = items[index]
            items[index] = current.copy(isCompleted = !current.isCompleted)
        }
    }
}

class TodoUnitTests {

    @Test
    fun getTodosUseCase_returnsThreeTodos() = runTest {
        val repository = FakeTodoRepository()
        val getTodosUseCase = GetTodosUseCase(repository)

        val result = getTodosUseCase()

        assertEquals(3, result.size)
        assertEquals("Купить молоко", result[0].title)
        assertEquals("Позвонить маме", result[1].title)
        assertEquals("Сделать ДЗ по Android", result[2].title)
    }

    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val repository = FakeTodoRepository()
        val toggleTodoUseCase = ToggleTodoUseCase(repository)
        val getTodosUseCase = GetTodosUseCase(repository)

        assertFalse(getTodosUseCase().first { it.id == 1 }.isCompleted)

        toggleTodoUseCase(1)
        assertTrue(getTodosUseCase().first { it.id == 1 }.isCompleted)

        toggleTodoUseCase(1)
        assertFalse(getTodosUseCase().first { it.id == 1 }.isCompleted)
    }
}