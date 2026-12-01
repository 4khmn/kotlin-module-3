package com.example.kotlin_module_3.todolist.data.local

import android.content.Context
import com.example.kotlin_module_3.todolist.data.model.TodoItemDto
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class TodoJsonDataSource(
    private val context: Context,
    private val assetFileName: String = "todos.json"
) {
    private val gson = Gson()

    fun getTodos(): List<TodoItemDto> {
        val json = context.assets.open(assetFileName).bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<TodoItemDto>>() {}.type
        return gson.fromJson(json, type)
    }
}