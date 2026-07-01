package com.example.crudtarefas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.Locale

class ProdutoAdapter(
    private val produtos: List<Produto>,
    private val aoEditar: (Produto) -> Unit,
    private val aoExcluir: (Produto) -> Unit
) : RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder>() {

    class ProdutoViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtTitulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val txtDescricao: TextView = itemView.findViewById(R.id.txtDescricao)
        val txtStatus: TextView = itemView.findViewById(R.id.txtStatus)
        val btnEditar: Button = itemView.findViewById(R.id.btnEditar)
        val btnExcluir: Button = itemView.findViewById(R.id.btnExcluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdutoViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produto, parent, false)
        return ProdutoViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProdutoViewHolder, position: Int) {
        val produto = produtos[position]
        val moeda = NumberFormat.getCurrencyInstance(Locale("pt", "BR"))

        holder.txtTitulo.text = produto.nome
        holder.txtDescricao.text = "${produto.descricao}\nContato: ${produto.contato}"
        holder.txtStatus.text = "${produto.categoria} | ${moeda.format(produto.preco)}\nComunidade: ${produto.acaoComunidade}"

        holder.btnEditar.setOnClickListener { aoEditar(produto) }
        holder.btnExcluir.setOnClickListener { aoExcluir(produto) }
    }

    override fun getItemCount(): Int = produtos.size
}

