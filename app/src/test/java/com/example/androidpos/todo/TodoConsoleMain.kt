package com.example.androidpos.todo

import com.example.androidpos.todo.data.local.TodoLocalDataSource
import com.example.androidpos.todo.data.repository.TodoRepositoryImpl
import com.example.androidpos.todo.domain.usecase.AddTodoUseCase
import com.example.androidpos.todo.domain.usecase.DeleteTodoUseCase
import com.example.androidpos.todo.domain.usecase.GetTodosUseCase
import com.example.androidpos.todo.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

fun main() = runBlocking {
    val dataSource = TodoLocalDataSource()
    val repository = TodoRepositoryImpl(dataSource)

    val addTodo = AddTodoUseCase(repository)
    val getTodos = GetTodosUseCase(repository)
    val toggleTodo = ToggleTodoUseCase(repository)
    val deleteTodo = DeleteTodoUseCase(repository)

    addTodo("Estudar arquitetura MVVM")
    addTodo("Criar tela de TODO")

    val firstList = getTodos().first()
    println("Todos iniciais: ${firstList.map { it.title }}")

    if (firstList.isNotEmpty()) {
        toggleTodo(firstList.first().id)
        deleteTodo(firstList.last().id)
    }

    val finalList = getTodos().first()
    println("Todos finais: ${finalList.map { "${it.title}(${it.isCompleted})" }}")
}

