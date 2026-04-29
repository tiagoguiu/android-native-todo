package com.example.androidpos.todo.data.repository

import com.example.androidpos.todo.data.local.TodoLocalDataSource
import com.example.androidpos.todo.domain.model.Todo
import com.example.androidpos.todo.domain.repository.TodoRepository
import kotlinx.coroutines.flow.Flow

class TodoRepositoryImpl(
    private val localDataSource: TodoLocalDataSource
) : TodoRepository {

    override fun observeTodos(): Flow<List<Todo>> = localDataSource.observeTodos()

    override suspend fun addTodo(title: String) {
        localDataSource.addTodo(title)
    }

    override suspend fun toggleTodo(id: Long) {
        localDataSource.toggleTodo(id)
    }

    override suspend fun deleteTodo(id: Long) {
        localDataSource.deleteTodo(id)
    }
}

