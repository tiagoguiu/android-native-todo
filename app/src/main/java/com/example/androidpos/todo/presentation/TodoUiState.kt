package com.example.androidpos.todo.presentation

import com.example.androidpos.todo.domain.model.Todo

data class TodoUiState(
    val todos: List<Todo> = emptyList(),
    val isLoading: Boolean = true,
    val message: String = ""
)

