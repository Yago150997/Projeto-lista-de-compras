package com.example.lista_compras


import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.ArrayAdapter
import android.widget.AdapterView
import com.example.lista_compras.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val listaProdutos = mutableListOf<Produto>() // Sua lista de objetos
    private lateinit var adapter: ProdutoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Inicializa o adapter com a lista e atribui ao seu ListView
        adapter = ProdutoAdapter(this, listaProdutos)
        binding.listViewProdutos.adapter = adapter

        binding.btnInserir.setOnClickListener {
            val nome = binding.txtProduto.text.toString()
            if (nome.isNotEmpty()) {
                // Adiciona um objeto novo à lista
                listaProdutos.add(Produto(nome))
                adapter.notifyDataSetChanged() // Avisa o adapter para atualizar a tela
                binding.txtProduto.text.clear()
            }else{
                binding.txtProduto.error	=	"Preencha	um	valor"
            }
        }

        binding.listViewProdutos.setOnItemLongClickListener{
            adapterView:	AdapterView<*>,	view:	View,	position:	Int,	id:	Long	->
            //buscando	o	item	clicado
            val	item	= adapter.getItem(position)
            //removendo	o	item	clicado	da	lista
            adapter.remove(item)
            //retorno	indicando	que	o	click	foi	realizado	com	sucesso
            true
        }

    }
}