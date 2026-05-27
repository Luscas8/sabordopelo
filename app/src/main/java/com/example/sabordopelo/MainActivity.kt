package com.example.sabordopelo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import com.example.sabordopelo.ui.*

class MainActivity : ComponentActivity() {
    private val viewModel: EstoqueViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                var telaAtual by remember { mutableStateOf("estoque") }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            NavigationBarItem(
                                selected = telaAtual == "estoque",
                                onClick = { telaAtual = "estoque" },
                                icon = { Text("📦") },
                                label = { Text("Estoque") }
                            )
                            NavigationBarItem(
                                selected = telaAtual == "pedido",
                                onClick = { telaAtual = "pedido" },
                                icon = { Text("📝") },
                                label = { Text("Nova Comanda") }
                            )
                            NavigationBarItem(
                                selected = telaAtual == "historico",
                                onClick = { telaAtual = "historico" },
                                icon = { Text("📜") },
                                label = { Text("Histórico") }
                            )
                            NavigationBarItem(
                                selected = telaAtual == "adicionar",
                                onClick = { telaAtual = "adicionar" },
                                icon = { Text("➕") },
                                label = { Text("Produtos") }
                            )
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        when (telaAtual) {
                            "estoque" -> {
                                TelaEstoque(produtos = viewModel.listaProdutos)
                            }
                            "pedido" -> {
                                TelaNovoPedido(
                                    produtos = viewModel.listaProdutos,
                                    onFinalizarPedido = { nome, itens ->
                                        viewModel.finalizarPedido(nome, itens)
                                        telaAtual = "historico"
                                    }
                                )
                            }
                            "historico" -> {
                                TelaHistoricoPedidos(pedidos = viewModel.listaPedidos)
                            }
                            "adicionar" -> {
                                TelaAdicionarProduto(onAdicionar = { nome, preco, qtd, cat ->
                                    viewModel.adicionarOuAtualizarProduto(nome, preco, qtd, cat)
                                    telaAtual = "estoque"
                                })
                            }
                        }
                    }
                }
            }
        }
    }
}
