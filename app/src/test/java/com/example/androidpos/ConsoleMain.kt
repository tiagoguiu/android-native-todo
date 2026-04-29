package com.example.androidpos

fun main() {
    val pessoas = listOf(
        Pessoa(nome = "Ana", age = 20),
        Pessoa(nome = "Bruno", age = 22),
        Pessoa(nome = "Carla", age = 30)
    )

    val resultado = filtrarIdadeMaiorQue21(pessoas)
    println("Resultado: ${resultado.map { it.nome }}")
}

