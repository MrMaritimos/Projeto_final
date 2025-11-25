// MainActivity.java
package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnProduto = findViewById(R.id.btnProduto);
        Button btnUsuario = findViewById(R.id.btnUsuario);
        Button btnExcluirUsuario = findViewById(R.id.btnExcluirUsuario);
        Button btnExluir = findViewById(R.id.btnExluir); // Excluir Produto
        Button btnPesquisar = findViewById(R.id.btnPesquisar);

        // Só Admin vê botões de cadastro e exclusão
        if (UsuarioAtual.nivelAcesso != 1) {
            btnUsuario.setVisibility(View.GONE);
            btnExcluirUsuario.setVisibility(View.GONE);
            btnExluir.setVisibility(View.GONE);
        }

        btnPesquisar.setOnClickListener(v -> startActivity(
                new Intent(this, BuscarProdutoActivity.class)));

        btnProduto.setOnClickListener(v -> startActivity(
                new Intent(this, CadastrarProdutoActivity.class)));

        btnUsuario.setOnClickListener(v -> startActivity(
                new Intent(this, CadastrarUsuarioActivity.class)));

        // Exemplo simples de exclusão de produto (pode melhorar depois)
        btnExluir.setOnClickListener(v -> Toast.makeText(this,
                "Funcionalidade de exclusão será implementada na próxima versão", Toast.LENGTH_LONG).show());
    }
}