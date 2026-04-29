package com.example.androidpos.todo.domain.usecase

import com.example.androidpos.todo.domain.repository.TodoRepository

class AddTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(title: String) {
        repository.addTodo(title)
    }
}

