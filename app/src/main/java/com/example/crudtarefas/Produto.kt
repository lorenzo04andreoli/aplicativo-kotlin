package com.example.crudtarefas

data class Produto(
    val id: Int,
    val nome: String,
    val descricao: String,
    val categoria: String,
    val preco: Double,
    val contato: String,
    val acaoComunidade: String
)
