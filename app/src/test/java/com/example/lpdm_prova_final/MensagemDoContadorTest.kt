package com.example.lpdm_prova_final

import org.junit.Assert.assertEquals
import org.junit.Test

class MensagemDoContadorTest {

    @Test
    fun listaVazia() {
        assertEquals("Sua lista está vazia", mensagemDoContador(0))
    }

    @Test
    fun umItem() {
        assertEquals("1 item na lista", mensagemDoContador(1))
    }

    @Test
    fun tresItens() {
        assertEquals("3 itens na lista", mensagemDoContador(3))
    }
}
