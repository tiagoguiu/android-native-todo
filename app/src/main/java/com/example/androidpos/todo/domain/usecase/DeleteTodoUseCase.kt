package com.example.androidpos.todo.domain.usecase

import com.example.androidpos.todo.domain.repository.TodoRepository

class DeleteTodoUseCase(private val repository: TodoRepository) {
    suspend operator fun invoke(id: Long) {
        repository.deleteTodo(id)
    }
}

