package com.example.sabordopelo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.sabordopelo.data.PedidoComItens
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun TelaHistoricoPedidos(pedidos: List<PedidoComItens>) {
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault())
    val hoje = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(Date())
    
    val totalVendidoHoje = pedidos
        .filter { dateFormat.format(Date(it.pedido.data)).startsWith(hoje) }
        .sumOf { it.pedido.valorTotal }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Histórico de Comandas", style = MaterialTheme.typography.headlineMedium)
        
        // Card de Resumo do Dia
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(modifier = Modifier.padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                Text(text = "Vendas de Hoje", style = MaterialTheme.typography.titleMedium)
                Text(
                    text = "R$ ${"%.2f".format(totalVendidoHoje)}",
                    style = MaterialTheme.typography.headlineLarge,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        if (pedidos.isEmpty()) {
            Text(text = "Nenhuma comanda registrada ainda.", style = MaterialTheme.typography.bodyLarge)
        } else {
            LazyColumn {
                items(pedidos) { pedidoComItens ->
                    Card(
                        modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = pedidoComItens.pedido.nomeCliente,
                                    style = MaterialTheme.typography.titleLarge
                                )
                                Text(
                                    text = "R$ ${"%.2f".format(pedidoComItens.pedido.valorTotal)}",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                            Text(
                                text = dateFormat.format(Date(pedidoComItens.pedido.data)),
                                style = MaterialTheme.typography.bodySmall
                            )
                            HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
                            
                            pedidoComItens.itens.forEach { item ->
                                Text(
                                    text = "${item.quantidade}x ${item.nomeProduto} - R$ ${"%.2f".format(item.precoUnitario * item.quantidade)}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
