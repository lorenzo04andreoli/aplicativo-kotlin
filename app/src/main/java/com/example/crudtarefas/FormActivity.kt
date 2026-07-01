package com.example.crudtarefas

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class FormActivity : Activity() {
    private var produtoId: Int = -1
    private lateinit var repository: ProdutoRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_form)

        repository = ProdutoRepository(this)

        val txtTituloTela = findViewById<TextView>(R.id.txtTituloTela)
        val editTitulo = findViewById<EditText>(R.id.editTitulo)
        val editDescricao = findViewById<EditText>(R.id.editDescricao)
        val editStatus = findViewById<EditText>(R.id.editStatus)
        val editPreco = findViewById<EditText>(R.id.editPreco)
        val editContato = findViewById<EditText>(R.id.editContato)
        val editAcaoComunidade = findViewById<EditText>(R.id.editAcaoComunidade)
        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        produtoId = intent.getIntExtra("id", -1)

        if (produtoId != -1) {
            txtTituloTela.text = "Editar produto ou servico"
            repository.buscarPorId(produtoId)?.let { produto ->
                editTitulo.setText(produto.nome)
                editDescricao.setText(produto.descricao)
                editStatus.setText(produto.categoria)
                editPreco.setText(produto.preco.toString())
                editContato.setText(produto.contato)
                editAcaoComunidade.setText(produto.acaoComunidade)
            }
        }

        btnSalvar.setOnClickListener {
            val nome = editTitulo.text.toString().trim()
            val descricao = editDescricao.text.toString().trim()
            val categoria = editStatus.text.toString().trim()
            val precoTexto = editPreco.text.toString().trim().replace(',', '.')
            val contato = editContato.text.toString().trim()
            val acaoComunidade = editAcaoComunidade.text.toString().trim()
            val preco = precoTexto.toDoubleOrNull()

            if (nome.isEmpty() || descricao.isEmpty() || categoria.isEmpty() || preco == null || contato.isEmpty() || acaoComunidade.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos corretamente", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (produtoId == -1) {
                repository.adicionar(nome, descricao, categoria, preco, contato, acaoComunidade)
                Toast.makeText(this, "Produto ou servico cadastrado", Toast.LENGTH_SHORT).show()
            } else {
                repository.atualizar(produtoId, nome, descricao, categoria, preco, contato, acaoComunidade)
                Toast.makeText(this, "Produto ou servico atualizado", Toast.LENGTH_SHORT).show()
            }

            finish()
        }
    }
}
