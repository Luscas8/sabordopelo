package com.example.sabordopelo.model

data class Produto(
    val id: Int,
    val nome: String,
    val preco: Double,
    val estoqueAtual: Int
)

data class Pedido(
    val id: Int,
    val nomeCliente: String,
    val itens: List<Produto>,
    val total: Double
)
