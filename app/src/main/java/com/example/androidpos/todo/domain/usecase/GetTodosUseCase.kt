package com.example.androidpos.todo.domain.usecase

import com.example.androidpos.todo.domain.model.Todo
import com.example.androidpos.todo.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class GetTodosUseCase(private val repository: TodoRepository) {
    operator fun invoke(): Flow<List<Todo>> = repository.observeTodos()
}

