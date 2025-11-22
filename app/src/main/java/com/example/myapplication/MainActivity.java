package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Button btnProduto, btnUsuario;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        btnProduto = findViewById(R.id.btnProduto);
        btnUsuario = findViewById(R.id.btnUsuario);


        btnProduto.setOnClickListener(v -> startActivity(
                new Intent(this, CadastrarProdutoActivity.class)));


        btnUsuario.setOnClickListener(v -> startActivity(
                new Intent(this, CadastrarUsuarioActivity.class)));
    }
}
