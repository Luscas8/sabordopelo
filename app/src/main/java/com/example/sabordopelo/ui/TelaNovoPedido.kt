package com.example.sabordopelo.ui

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.sabordopelo.data.ProdutoEntity

@Composable
fun TelaNovoPedido(
    produtos: List<ProdutoEntity>,
    onFinalizarPedido: (String, Map<Int, Int>) -> Unit
) {
    val context = LocalContext.current
    var nomeCliente by remember { mutableStateOf("") }
    val carrinho = remember { mutableStateMapOf<Int, Int>() }

    // Agrupar produtos por categoria
    val produtosPorCategoria = produtos.filter { it.categoria != "Insumos" }
        .groupBy { it.categoria }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Nova Comanda", style = MaterialTheme.typography.headlineMedium)
            
            // Botão de compartilhar rascunho (opcional)
            if (carrinho.any { it.value > 0 }) {
                IconButton(onClick = { 
                    compartilharComanda(context, nomeCliente, carrinho, produtos) 
                }) {
                    Icon(Icons.Default.Share, contentDescription = "Compartilhar")
                }
            }
        }
        
        OutlinedTextField(
            value = nomeCliente,
            onValueChange = { nomeCliente = it },
            label = { Text("Nome do Cliente") },
            modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
        )

        LazyColumn(modifier = Modifier.weight(1.0f)) {
            produtosPorCategoria.forEach { (categoria, lista) ->
                item {
                    Text(
                        text = categoria,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(vertical = 8.dp)
                    )
                }
                items(lista) { produto ->
                    val qtd = carrinho[produto.id] ?: 0
                    Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                        Row(
                            modifier = Modifier.padding(12.dp).fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = produto.nome, style = MaterialTheme.typography.bodyLarge)
                                Text(text = "R$ ${"%.2f".format(produto.preco)}", style = MaterialTheme.typography.bodySmall)
                            }

                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(onClick = { if (qtd > 0) carrinho[produto.id] = qtd - 1 }) {
                                    Icon(Icons.Default.Remove, contentDescription = "Remover")
                                }
                                Text(text = qtd.toString(), modifier = Modifier.padding(horizontal = 8.dp))
                                IconButton(onClick = { if (qtd < produto.estoqueAtual) carrinho[produto.id] = qtd + 1 }) {
                                    Icon(Icons.Default.Add, contentDescription = "Adicionar")
                                }
                            }
                        }
                    }
                }
            }
        }

        val total = carrinho.entries.sumOf { (id, qtd) ->
            val p = produtos.find { it.id == id }
            (p?.preco ?: 0.0) * qtd
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(text = "Total:", style = MaterialTheme.typography.headlineSmall)
            Text(text = "R$ ${"%.2f".format(total)}", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.primary)
        }

        Button(
            onClick = { onFinalizarPedido(nomeCliente, carrinho.toMap()) },
            modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
            enabled = nomeCliente.isNotBlank() && carrinho.values.any { it > 0 }
        ) {
            Text("Finalizar e Salvar")
        }
    }
}

fun compartilharComanda(context: Context, cliente: String, carrinho: Map<Int, Int>, produtos: List<ProdutoEntity>) {
    var texto = "*Sabor do Pelô - Comanda*\n"
    texto += "Cliente: ${if(cliente.isBlank()) "Não informado" else cliente}\n"
    texto += "----------------------------\n"
    
    var total = 0.0
    carrinho.forEach { (id, qtd) ->
        if (qtd > 0) {
            val p = produtos.find { it.id == id }
            if (p != null) {
                val subtotal = p.preco * qtd
                total += subtotal
                texto += "${qtd}x ${p.nome} - R$ ${"%.2f".format(subtotal)}\n"
            }
        }
    }
    texto += "----------------------------\n"
    texto += "*Total: R$ ${"%.2f".format(total)}*"

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, texto)
    }
    context.startActivity(Intent.createChooser(intent, "Enviar Comanda para..."))
}
