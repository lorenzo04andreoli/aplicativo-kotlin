package com.example.crudtarefas

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ProdutoRepository(context: Context) : SQLiteOpenHelper(context, NOME_BANCO, null, VERSAO_BANCO) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE produtos_servicos (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nome TEXT NOT NULL,
                descricao TEXT NOT NULL,
                categoria TEXT NOT NULL,
                preco REAL NOT NULL,
                contato TEXT NOT NULL,
                acao_comunidade TEXT NOT NULL
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS produtos_servicos")
        onCreate(db)
    }

    fun listar(): List<Produto> {
        val produtos = mutableListOf<Produto>()
        val cursor = readableDatabase.rawQuery(
            "SELECT id, nome, descricao, categoria, preco, contato, acao_comunidade FROM produtos_servicos ORDER BY nome",
            null
        )

        cursor.use {
            while (it.moveToNext()) {
                produtos.add(
                    Produto(
                        id = it.getInt(0),
                        nome = it.getString(1),
                        descricao = it.getString(2),
                        categoria = it.getString(3),
                        preco = it.getDouble(4),
                        contato = it.getString(5),
                        acaoComunidade = it.getString(6)
                    )
                )
            }
        }

        return produtos
    }

    fun buscarPorId(id: Int): Produto? {
        val cursor = readableDatabase.rawQuery(
            "SELECT id, nome, descricao, categoria, preco, contato, acao_comunidade FROM produtos_servicos WHERE id = ?",
            arrayOf(id.toString())
        )

        cursor.use {
            if (!it.moveToFirst()) return null
            return Produto(
                id = it.getInt(0),
                nome = it.getString(1),
                descricao = it.getString(2),
                categoria = it.getString(3),
                preco = it.getDouble(4),
                contato = it.getString(5),
                acaoComunidade = it.getString(6)
            )
        }
    }

    fun adicionar(nome: String, descricao: String, categoria: String, preco: Double, contato: String, acaoComunidade: String) {
        writableDatabase.insert("produtos_servicos", null, valores(nome, descricao, categoria, preco, contato, acaoComunidade))
    }

    fun atualizar(id: Int, nome: String, descricao: String, categoria: String, preco: Double, contato: String, acaoComunidade: String) {
        writableDatabase.update(
            "produtos_servicos",
            valores(nome, descricao, categoria, preco, contato, acaoComunidade),
            "id = ?",
            arrayOf(id.toString())
        )
    }

    fun remover(id: Int) {
        writableDatabase.delete("produtos_servicos", "id = ?", arrayOf(id.toString()))
    }

    fun popularExemplosSeVazio() {
        if (listar().isNotEmpty()) return

        adicionar(
            "Cesta de hortifruti",
            "Selecao semanal de frutas, verduras e legumes de produtores locais.",
            "Produto",
            38.90,
            "WhatsApp: (41) 99999-1001",
            "Prioriza agricultores do bairro e reduz desperdicio com encomendas antecipadas."
        )
        adicionar(
            "Kit lanche escolar",
            "Combo com sanduiche natural, fruta e suco para estudantes da comunidade.",
            "Servico",
            14.50,
            "WhatsApp: (41) 99999-1002",
            "Oferece desconto para familias cadastradas em projetos sociais locais."
        )
        adicionar(
            "Entrega solidaria",
            "Entrega de compras para idosos e moradores com mobilidade reduzida.",
            "Servico",
            8.00,
            "WhatsApp: (41) 99999-1003",
            "Facilita o acesso de moradores aos produtos essenciais do mercadinho."
        )
    }

    private fun valores(nome: String, descricao: String, categoria: String, preco: Double, contato: String, acaoComunidade: String): ContentValues {
        return ContentValues().apply {
            put("nome", nome)
            put("descricao", descricao)
            put("categoria", categoria)
            put("preco", preco)
            put("contato", contato)
            put("acao_comunidade", acaoComunidade)
        }
    }

    companion object {
        private const val NOME_BANCO = "mercadinho_comunitario.db"
        private const val VERSAO_BANCO = 1
    }
}
