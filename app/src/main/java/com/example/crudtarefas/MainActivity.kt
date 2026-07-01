package com.example.crudtarefas

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : Activity() {
    private lateinit var recyclerProdutos: RecyclerView
    private lateinit var repository: ProdutoRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        repository = ProdutoRepository(this)
        repository.popularExemplosSeVazio()

        recyclerProdutos = findViewById(R.id.recyclerProdutos)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionar)

        recyclerProdutos.layoutManager = LinearLayoutManager(this)

        btnAdicionar.setOnClickListener {
            startActivity(Intent(this, FormActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        carregarLista()
    }

    private fun carregarLista() {
        recyclerProdutos.adapter = ProdutoAdapter(
            repository.listar(),
            aoEditar = { produto ->
                val intent = Intent(this, FormActivity::class.java)
                intent.putExtra("id", produto.id)
                startActivity(intent)
            },
            aoExcluir = { produto ->
                repository.remover(produto.id)
                carregarLista()
            }
        )
    }
}

