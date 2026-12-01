package com.example.kotlin_module_3.todolist

import android.content.Context
import androidx.activity.ComponentActivity
import androidx.compose.ui.test.assertIsOff
import androidx.compose.ui.test.assertIsOn
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithContentDescription
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.kotlin_module_3.todolist.data.local.TodoJsonDataSource
import com.example.kotlin_module_3.todolist.data.repository.TodoRepositoryImpl
import com.example.kotlin_module_3.todolist.domain.usecase.GetTodosUseCase
import com.example.kotlin_module_3.todolist.domain.usecase.ToggleTodoUseCase
import com.example.kotlin_module_3.todolist.navigation.TodoNavGraph
import com.example.kotlin_module_3.todolist.presentation.viewmodel.TodoViewModel
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class TodoUiTests {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<ComponentActivity>()

    private lateinit var viewModel: TodoViewModel

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val repository = TodoRepositoryImpl(TodoJsonDataSource(context))
        viewModel = TodoViewModel(
            getTodosUseCase = GetTodosUseCase(repository),
            toggleTodoUseCase = ToggleTodoUseCase(repository)
        )

        composeTestRule.setContent {
            TodoNavGraph(viewModel = viewModel)
        }
    }

    @Test
    fun allThreeTodosFromJson_areDisplayed() {
        composeTestRule.onNodeWithText("Купить молоко").assertExists()
        composeTestRule.onNodeWithText("Позвонить маме").assertExists()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertExists()
    }

    @Test
    fun checkbox_togglesCompletedState() {
        val milkCheckbox = composeTestRule.onNodeWithContentDescription("Checkbox_Купить молоко")

        milkCheckbox.assertIsOff()
        milkCheckbox.performClick()
        milkCheckbox.assertIsOn()
        milkCheckbox.performClick()
        milkCheckbox.assertIsOff()
    }

    @Test
    fun navigation_fromListToDetailAndBackToList() {
        // List -> Detail
        composeTestRule.onNodeWithText("Купить молоко").performClick()
        composeTestRule.onNodeWithText("2 литра, обезжиренное").assertExists()
        composeTestRule.onNodeWithText("Назад").assertExists()

        // Detail -> List
        composeTestRule.onNodeWithText("Назад").performClick()
        composeTestRule.onNodeWithText("Позвонить маме").assertExists()
        composeTestRule.onNodeWithText("Сделать ДЗ по Android").assertExists()
    }
}