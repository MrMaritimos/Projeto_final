// CadastrarUsuarioActivity.java
package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CadastrarUsuarioActivity extends AppCompatActivity {

    private EditText edtNomeCompleto, edtLogin, edtSenha;
    private Spinner spNivelAcesso;
    private Button btnSalvarUsuario;
    private DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.usuario);

        db = new DatabaseHelper(this);

        edtNomeCompleto = findViewById(R.id.edtNomeCompleto);
        edtLogin = findViewById(R.id.edtLogin);
        edtSenha = findViewById(R.id.edtSenha);
        spNivelAcesso = findViewById(R.id.spNivelAcesso);
        btnSalvarUsuario = findViewById(R.id.btnSalvarUsuario);

        configurarSpinner();
        configurarBotaoSalvar();
    }

    private void configurarSpinner() {
        String[] niveis = {"Selecione o nível de acesso", "Administrador", "Operador"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, niveis);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spNivelAcesso.setAdapter(adapter);
    }

    private void configurarBotaoSalvar() {
        btnSalvarUsuario.setOnClickListener(v -> {
            String nome = edtNomeCompleto.getText().toString().trim();
            String login = edtLogin.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();
            String nivelStr = spNivelAcesso.getSelectedItem().toString();

            if (nome.isEmpty() || login.isEmpty() || senha.isEmpty() ||
                    nivelStr.equals("Selecione o nível de acesso")) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            int nivel = nivelStr.equals("Administrador") ? 1 : 2;

            boolean sucesso = db.inserirUsuario(nome, login, senha, nivel);
            if (sucesso) {
                Toast.makeText(this, "Usuário cadastrado com sucesso!", Toast.LENGTH_LONG).show();
                finish(); // volta para o menu
            } else {
                Toast.makeText(this, "Erro: login já existe ou falha no banco", Toast.LENGTH_LONG).show();
            }
        });
    }
}