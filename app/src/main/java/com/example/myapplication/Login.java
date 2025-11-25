package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class Login extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        Button entrar = findViewById(R.id.btnEntrar);
        EditText login = findViewById(R.id.txtLogin);
        EditText senha = findViewById(R.id.txtSenha);

        int nivel = 1; //(int) (Math.random() * 2) + 1;

        if (nivel == 1) {
            entrar.setOnClickListener(v -> {
                startActivity(new Intent(this, BuscarProdutoActivity.class));
            });
        } else if (nivel == 2) {
            entrar.setOnClickListener(v -> startActivity(
                    new Intent(this, MainActivity.class)));
        }

    }
    }

