package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class BuscarProdutoActivity extends AppCompatActivity {

    private RecyclerView recyclerProdutos;
    private TextView tvEmpty, tvContador;
    private ProdutoAdapter adapter;
    private ArrayList<Produto> listaProdutos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_produto);

        recyclerProdutos = findViewById(R.id.recyclerProdutos);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvContador = findViewById(R.id.tvContador);
        SearchView searchView = findViewById(R.id.searchView);

        // Dados de exemplo
        listaProdutos = new ArrayList<>();
        listaProdutos.add(new Produto("Parafuso M8", "Matéria-prima", 150, null));
        listaProdutos.add(new Produto("Motor Elétrico", "Peça acabada", 8, null));
        listaProdutos.add(new Produto("Óleo Lubrificante", "Insumo", 45, null));
        listaProdutos.add(new Produto("Chave de Fenda", "Insumo", 32, null));
        listaProdutos.add(new Produto("Fita Isolante", "Insumo", 100, null));

        adapter = new ProdutoAdapter(listaProdutos);
        recyclerProdutos.setLayoutManager(new LinearLayoutManager(this));
        recyclerProdutos.setAdapter(adapter);

        atualizarContador(listaProdutos.size(), listaProdutos.size());

        // CLIQUE NO ITEM → abre o diálogo
        adapter.setOnItemClickListener(position -> {
            Produto produto = adapter.getItemFiltrado(position);
            mostrarDialogoAlterarQuantidade(produto, position);
        });

        // BUSCA EM TEMPO REAL
        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapter.filtrar(query);
                atualizarContador(listaProdutos.size(), adapter.getItemCount());
                atualizarVisibilidade();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filtrar(newText);
                atualizarContador(listaProdutos.size(), adapter.getItemCount());
                atualizarVisibilidade();
                return true;
            }
        });
    }

    private void mostrarDialogoAlterarQuantidade(Produto produto, int posicaoFiltrada) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_alterar_quantidade, null);
        builder.setView(view);

        TextView tvNome = view.findViewById(R.id.tvNomeProduto);
        EditText edtQuantidade = view.findViewById(R.id.edtQuantidade);
        Button btnMenos = view.findViewById(R.id.btnMenos);
        Button btnMais = view.findViewById(R.id.btnMais);

        tvNome.setText(produto.getNome());
        edtQuantidade.setText(String.valueOf(produto.getQuantidade()));

        AlertDialog dialog = builder.create();

        btnMenos.setOnClickListener(v -> {
            int qtd = Integer.parseInt(edtQuantidade.getText().toString());
            if (qtd > 0) {
                edtQuantidade.setText(String.valueOf(qtd - 1));
            }
        });

        btnMais.setOnClickListener(v -> {
            int qtd = Integer.parseInt(edtQuantidade.getText().toString());
            edtQuantidade.setText(String.valueOf(qtd + 1));
        });

        view.findViewById(R.id.btnConfirmar).setOnClickListener(v -> {
            int novaQtd = Integer.parseInt(edtQuantidade.getText().toString());

            // Atualiza o objeto original na lista principal
            int posicaoReal = listaProdutos.indexOf(produto);
            if (posicaoReal != -1) {
                listaProdutos.get(posicaoReal).setQuantidade(novaQtd);
            }

            adapter.notifyItemChanged(posicaoFiltrada);
            atualizarContador(listaProdutos.size(), adapter.getItemCount());

            Toast.makeText(this, "Quantidade atualizada!", Toast.LENGTH_SHORT).show();
            dialog.dismiss();
        });

        view.findViewById(R.id.btnCancelar).setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    private void atualizarContador(int total, int encontrados) {
        if (encontrados == total) {
            tvContador.setText(total + " produtos em estoque");
        } else {
            tvContador.setText(encontrados + " de " + total + " encontrados");
        }
    }

    private void atualizarVisibilidade() {
        if (adapter.getItemCount() == 0) {
            tvEmpty.setVisibility(View.VISIBLE);
            recyclerProdutos.setVisibility(View.GONE);
        } else {
            tvEmpty.setVisibility(View.GONE);
            recyclerProdutos.setVisibility(View.VISIBLE);
        }
    }
}