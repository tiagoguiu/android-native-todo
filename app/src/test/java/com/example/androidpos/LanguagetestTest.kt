package com.example.androidpos

import org.junit.Assert.assertEquals
import org.junit.Test

class LanguagetestTest {

    @Test
    fun filtraApenasMaioresQue21() {
        val lista = listOf(
            Pessoa(nome = "Ana", age = 20),
            Pessoa(nome = "Bruno", age = 22),
            Pessoa(nome = "Carla", age = 30)
        )

        val resultado = filtrarIdadeMaiorQue21(lista)

        assertEquals(2, resultado.size)
        assertEquals(listOf("Bruno", "Carla"), resultado.map { it.nome })
    }
}

