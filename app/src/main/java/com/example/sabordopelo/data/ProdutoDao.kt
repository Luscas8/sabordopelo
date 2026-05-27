package com.example.sabordopelo.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface ProdutoDao {
    @Query("SELECT * FROM produtos")
    fun getAllProdutos(): List<ProdutoEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertProduto(produto: ProdutoEntity)

    @Query("UPDATE produtos SET estoqueAtual = :novoEstoque WHERE id = :id")
    fun atualizarEstoque(id: Int, novoEstoque: Int)
}
