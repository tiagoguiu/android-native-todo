package com.example.androidpos.todo.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.androidpos.todo.data.local.TodoLocalDataSource
import com.example.androidpos.todo.data.repository.TodoRepositoryImpl
import com.example.androidpos.todo.domain.usecase.AddTodoUseCase
import com.example.androidpos.todo.domain.usecase.DeleteTodoUseCase
import com.example.androidpos.todo.domain.usecase.GetTodosUseCase
import com.example.androidpos.todo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TodoViewModel(
    private val getTodosUseCase: GetTodosUseCase,
    private val addTodoUseCase: AddTodoUseCase,
    private val toggleTodoUseCase: ToggleTodoUseCase,
    private val deleteTodoUseCase: DeleteTodoUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(TodoUiState())
    val uiState: StateFlow<TodoUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getTodosUseCase().collect { todos ->
                _uiState.value = TodoUiState(
                    todos = todos,
                    isLoading = false,
                    message = if (todos.isEmpty()) "Nenhuma tarefa por enquanto." else ""
                )
            }
        }
    }

    fun addTodo(title: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) {
            _uiState.update { it.copy(message = "Digite um titulo valido.") }
            return
        }

        viewModelScope.launch {
            addTodoUseCase(cleanTitle)
            _uiState.update { it.copy(message = "") }
        }
    }

    fun toggleTodo(id: Long) {
        viewModelScope.launch { toggleTodoUseCase(id) }
    }

    fun deleteTodo(id: Long) {
        viewModelScope.launch { deleteTodoUseCase(id) }
    }

    class Factory : ViewModelProvider.Factory {
        @Suppress("UNCHECKED_CAST")
        override fun <T : ViewModel> create(modelClass: Class<T>): T {
            val dataSource = TodoLocalDataSource()
            val repository = TodoRepositoryImpl(dataSource)
            return TodoViewModel(
                getTodosUseCase = GetTodosUseCase(repository),
                addTodoUseCase = AddTodoUseCase(repository),
                toggleTodoUseCase = ToggleTodoUseCase(repository),
                deleteTodoUseCase = DeleteTodoUseCase(repository)
            ) as T
        }
    }
}

