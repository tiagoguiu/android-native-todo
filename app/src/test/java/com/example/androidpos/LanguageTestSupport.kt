package com.example.androidpos

data class Pessoa(
    val nome: String,
    val age: Int
)

fun filtrarIdadeMaiorQue21(lista: List<Pessoa>): List<Pessoa> {
    return lista.filter { it.age > 21 }
}

