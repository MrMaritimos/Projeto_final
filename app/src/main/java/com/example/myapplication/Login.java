// Login.java
package com.example.myapplication;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Login extends AppCompatActivity {
        /*
        Já vou logo avisando que esses códigos são uma mistura grotesca de tutoriais
        no youtube, códigos opensource e um bom chatgpt pra ajudar aa colar tudo direitinho e
        corrigir algumas coisas (Já que tava basicamente tudo com erro durante o projeto)
         */
    private EditText txtLogin, txtSenha;
    private Button btnEntrar;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login);

        db = new DatabaseHelper(this);
        txtLogin = findViewById(R.id.txtLogin);
        txtSenha = findViewById(R.id.txtSenha);
        btnEntrar = findViewById(R.id.btnEntrar);

        btnEntrar.setOnClickListener(v -> {
            String login = txtLogin.getText().toString().trim();
            String senha = txtSenha.getText().toString();

            if (login.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha login e senha", Toast.LENGTH_SHORT).show();
                return;
            }

            if (db.verificarLogin(login, senha)) {
                if (UsuarioAtual.nivelAcesso == 1) { // Administrador
                    startActivity(new Intent(this, MainActivity.class));
                } else { // Operador
                    startActivity(new Intent(this, BuscarProdutoActivity.class));
                }
                finish();
            } else {
                Toast.makeText(this, "Login ou senha incorretos", Toast.LENGTH_LONG).show();
            }
        });
    }
}