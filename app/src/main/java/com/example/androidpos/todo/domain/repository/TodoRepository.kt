package com.example.androidpos.todo.domain.repository

import com.example.androidpos.todo.domain.model.Todo
import kotlinx.coroutines.flow.Flow

interface TodoRepository {
    fun observeTodos(): Flow<List<Todo>>
    suspend fun addTodo(title: String)
    suspend fun toggleTodo(id: Long)
    suspend fun deleteTodo(id: Long)
}

