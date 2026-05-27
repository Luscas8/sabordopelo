package com.example.sabordopelo.ui

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.sabordopelo.data.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class EstoqueViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application)
    private val produtoDao = database.produtoDao()
    private val pedidoDao = database.pedidoDao()

    val listaProdutos = mutableStateListOf<ProdutoEntity>()
    val listaPedidos = mutableStateListOf<PedidoComItens>()

    init {
        carregarEstoque()
        carregarPedidos()
    }

    fun carregarEstoque() {
        viewModelScope.launch(Dispatchers.IO) {
            val produtosDoBanco = produtoDao.getAllProdutos()
            if (produtosDoBanco.isEmpty()) {
                val itensIniciais = listOf(
                    ProdutoEntity(nome = "Hambúrguer Bovino", preco = 18.00, estoqueAtual = 25, categoria = "Lanches"),
                    ProdutoEntity(nome = "Pão de Hambúrguer", preco = 2.50, estoqueAtual = 10, categoria = "Insumos"),
                    ProdutoEntity(nome = "Queijo Prato (kg)", preco = 32.00, estoqueAtual = 8, categoria = "Insumos"),
                    ProdutoEntity(nome = "Batata Frita", preco = 15.00, estoqueAtual = 12, categoria = "Acompanhamentos"),
                    ProdutoEntity(nome = "Coca-Cola", preco = 6.00, estoqueAtual = 30, categoria = "Bebidas")
                )
                itensIniciais.forEach { produtoDao.insertProduto(it) }
                launch(Dispatchers.Main) { listaProdutos.addAll(produtoDao.getAllProdutos()) }
            } else {
                launch(Dispatchers.Main) {
                    listaProdutos.clear()
                    listaProdutos.addAll(produtosDoBanco)
                }
            }
        }
    }

    fun carregarPedidos() {
        viewModelScope.launch(Dispatchers.IO) {
            val pedidos = pedidoDao.getAllPedidosComItens()
            launch(Dispatchers.Main) {
                listaPedidos.clear()
                listaPedidos.addAll(pedidos)
            }
        }
    }

    fun finalizarPedido(nomeCliente: String, itensNoCarrinho: Map<Int, Int>) {
        viewModelScope.launch(Dispatchers.IO) {
            var total = 0.0
            val itensParaInserir = mutableListOf<ItemPedidoEntity>()

            itensNoCarrinho.forEach { (produtoId, qtd) ->
                val produto = listaProdutos.find { it.id == produtoId }
                if (produto != null) {
                    total += produto.preco * qtd
                    itensParaInserir.add(
                        ItemPedidoEntity(
                            pedidoId = 0, // Será atualizado após inserir o pedido
                            produtoId = produtoId,
                            nomeProduto = produto.nome,
                            quantidade = qtd,
                            precoUnitario = produto.preco
                        )
                    )
                    // Baixa no estoque
                    produtoDao.atualizarEstoque(produtoId, produto.estoqueAtual - qtd)
                }
            }

            val pedidoId = pedidoDao.insertPedido(
                PedidoEntity(nomeCliente = nomeCliente, valorTotal = total)
            ).toInt()

            val itensComIdCorreto = itensParaInserir.map { it.copy(pedidoId = pedidoId) }
            pedidoDao.insertItens(itensComIdCorreto)

            carregarEstoque()
            carregarPedidos()
        }
    }

    fun adicionarOuAtualizarProduto(nome: String, preco: Double, quantidade: Int, categoria: String) {
        viewModelScope.launch(Dispatchers.IO) {
            val produtoExistente = listaProdutos.find { it.nome.equals(nome, ignoreCase = true) }
            if (produtoExistente != null) {
                produtoDao.atualizarEstoque(produtoExistente.id, produtoExistente.estoqueAtual + quantidade)
            } else {
                produtoDao.insertProduto(ProdutoEntity(nome = nome, preco = preco, estoqueAtual = quantidade, categoria = categoria))
            }
            carregarEstoque()
        }
    }
}
