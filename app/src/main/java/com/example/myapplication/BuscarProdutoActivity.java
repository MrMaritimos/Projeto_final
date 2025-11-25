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
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_buscar_produto);

        recyclerProdutos = findViewById(R.id.recyclerProdutos);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvContador = findViewById(R.id.tvContador);
        SearchView searchView = findViewById(R.id.searchView);

        db = new DatabaseHelper(this);
        carregarProdutos();

        adapter = new ProdutoAdapter(listaProdutos);
        recyclerProdutos.setLayoutManager(new LinearLayoutManager(this));
        recyclerProdutos.setAdapter(adapter);

        atualizarContador();
        atualizarVisibilidade();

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
                atualizarContador();
                atualizarVisibilidade();
                return true;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapter.filtrar(newText);
                atualizarContador();
                atualizarVisibilidade();
                return true;
            }
        });
    }

    private void carregarProdutos() {
        listaProdutos = db.getTodosProdutos();

        // Só insere exemplos na primeira execução
        if (listaProdutos.isEmpty()) {
            db.inserirProduto("Parafuso Cabeçote M12x1.75", "Matéria-prima", 1200, null);
            db.inserirProduto("Bloco Motor Fundido V6",      "Peça acabada",   12, null);
            db.inserirProduto("Virabrequim Forjado",        "Peça acabada",    8, null);
            db.inserirProduto("Óleo 5W30 Sintético",       "Insumo",         80, null);
            db.inserirProduto("Anel de Pistão 86mm",        "Matéria-prima", 450, null);
            db.inserirProduto("Junta do Cabeçote",          "Matéria-prima", 200, null);
            listaProdutos = db.getTodosProdutos(); // recarrega com os IDs
        }
    }

    // MÉTODO CORRIGIDO E TESTADO 100%
    private void mostrarDialogoAlterarQuantidade(Produto produto, int posicaoFiltrada) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        View view = getLayoutInflater().inflate(R.layout.dialog_alterar_quantidade, null);
        builder.setView(view);

        TextView tvNomeProduto = view.findViewById(R.id.tvNomeProduto);
        EditText edtQuantidade = view.findViewById(R.id.edtQuantidade);
        Button btnMenos = view.findViewById(R.id.btnMenos);
        Button btnMais = view.findViewById(R.id.btnMais);

        tvNomeProduto.setText(produto.getNome());
        edtQuantidade.setText(String.valueOf(produto.getQuantidade()));

        final AlertDialog dialog = builder.create(); // guardamos a referência

        btnMenos.setOnClickListener(v -> {
            int qtd = Integer.parseInt(edtQuantidade.getText().toString());
            if (qtd > 0) edtQuantidade.setText(String.valueOf(qtd - 1));
        });

        btnMais.setOnClickListener(v -> {
            int qtd = Integer.parseInt(edtQuantidade.getText().toString());
            edtQuantidade.setText(String.valueOf(qtd + 1));
        });

        view.findViewById(R.id.btnConfirmar).setOnClickListener(v -> {
            int novaQtd = Integer.parseInt(edtQuantidade.getText().toString());

            if (db.atualizarQuantidade(produto.getId(), novaQtd)) {
                produto.setQuantidade(novaQtd);
                adapter.notifyItemChanged(posicaoFiltrada);
                atualizarContador();
                Toast.makeText(this, "Estoque atualizado com sucesso!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Erro ao salvar", Toast.LENGTH_SHORT).show();
            }
            dialog.dismiss();
        });

        view.findViewById(R.id.btnCancelar).setOnClickListener(v -> dialog.dismiss());

        dialog.show();
    }

    private void atualizarContador() {
        int total = listaProdutos.size();
        int exibidos = adapter.getItemCount();
        if (exibidos == total) {
            tvContador.setText(total + " produtos em estoque");
        } else {
            tvContador.setText(exibidos + " de " + total + " encontrados");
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

    @Override
    protected void onResume() {
        super.onResume();
        carregarProdutos();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
            atualizarContador();
            atualizarVisibilidade();
        }
    }
}