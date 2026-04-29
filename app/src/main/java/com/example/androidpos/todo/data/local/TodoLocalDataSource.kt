package com.example.androidpos.todo.data.local

import com.example.androidpos.todo.domain.model.Todo
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

class TodoLocalDataSource {
    private val todos = MutableStateFlow<List<Todo>>(emptyList())
    private var nextId = 1L

    fun observeTodos(): Flow<List<Todo>> = todos

    suspend fun addTodo(title: String) {
        val cleanTitle = title.trim()
        if (cleanTitle.isEmpty()) return

        val newTodo = Todo(
            id = nextId++,
            title = cleanTitle,
            isCompleted = false
        )
        todos.update { current -> current + newTodo }
    }

    suspend fun toggleTodo(id: Long) {
        todos.update { current ->
            current.map { todo ->
                if (todo.id == id) {
                    todo.copy(isCompleted = !todo.isCompleted)
                } else {
                    todo
                }
            }
        }
    }

    suspend fun deleteTodo(id: Long) {
        todos.update { current -> current.filterNot { it.id == id } }
    }
}

