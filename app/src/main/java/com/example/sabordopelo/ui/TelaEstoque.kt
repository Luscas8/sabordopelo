package com.example.sabordopelo.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.sabordopelo.data.ProdutoEntity

@Composable
fun TelaEstoque(produtos: List<ProdutoEntity>) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Estoque Sabor do Pelô", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(16.dp))

        LazyColumn {
            items(produtos) { produto ->
                Card(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(text = produto.nome, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            text = "Qtd: ${produto.estoqueAtual}",
                            color = if (produto.estoqueAtual < 5) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TelaEstoquePreview() {
    val produtosFake = listOf(
        ProdutoEntity(1, "Hambúrguer Bovino", 18.0, 25),
        ProdutoEntity(2, "Pão de Hambúrguer", 2.5, 3), // Vermelho (estoque baixo)
        ProdutoEntity(3, "Queijo Prato", 32.0, 10)
    )
    MaterialTheme {
        TelaEstoque(produtos = produtosFake)
    }
}
