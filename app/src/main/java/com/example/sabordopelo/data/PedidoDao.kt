package com.example.sabordopelo.data

import androidx.room.*

data class PedidoComItens(
    @Embedded val pedido: PedidoEntity,
    @Relation(
        parentColumn = "id",
        entityColumn = "pedidoId"
    )
    val itens: List<ItemPedidoEntity>
)

@Dao
interface PedidoDao {
    @Insert
    suspend fun insertPedido(pedido: PedidoEntity): Long

    @Insert
    suspend fun insertItens(itens: List<ItemPedidoEntity>)

    @Transaction
    @Query("SELECT * FROM pedidos ORDER BY data DESC")
    fun getAllPedidosComItens(): List<PedidoComItens>
}
