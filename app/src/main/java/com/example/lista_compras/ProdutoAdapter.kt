package com.example.lista_compras

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.TextView

class ProdutoAdapter(context: Context, lista: List<Produto>) :
    ArrayAdapter<Produto>(context, 0, lista) {

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context).inflate(R.layout.item_produto, parent, false)
        val produto = getItem(position)

        val checkBox = view.findViewById<CheckBox>(R.id.checkBoxProduto)
        val txtNome = view.findViewById<TextView>(R.id.txtNomeProduto)

        txtNome.text = produto?.nome
        checkBox.isChecked = produto?.marcado ?: false

        // Atualiza o estado do dado quando o checkbox é clicado
        checkBox.setOnCheckedChangeListener { _, isChecked ->
            produto?.marcado = isChecked
        }

        return view
    }
}