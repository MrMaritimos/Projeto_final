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

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.usuario);

        inicializarComponentes();
        configurarSpinner();
        configurarBotaoSalvar();
    }

    private void inicializarComponentes() {
        edtNomeCompleto = findViewById(R.id.edtNomeCompleto);
        edtLogin = findViewById(R.id.edtLogin);
        edtSenha = findViewById(R.id.edtSenha);
        spNivelAcesso = findViewById(R.id.spNivelAcesso);
        btnSalvarUsuario = findViewById(R.id.btnSalvarUsuario);
    }

    private void configurarSpinner() {
        String[] niveis = {
                "Selecione o nível de acesso",
                "Administrador",
                "Operador"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                niveis
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spNivelAcesso.setAdapter(adapter);
    }

    private void configurarBotaoSalvar() {
        btnSalvarUsuario.setOnClickListener(v -> {

            String nome = edtNomeCompleto.getText().toString().trim();
            String login = edtLogin.getText().toString().trim();
            String senha = edtSenha.getText().toString().trim();

            if (spNivelAcesso.getSelectedItem() == null) {
                Toast.makeText(this, "Selecione o nível de acesso", Toast.LENGTH_SHORT).show();
                return;
            }

            String nivel = spNivelAcesso.getSelectedItem().toString();

            if (nome.isEmpty() || login.isEmpty() || senha.isEmpty() ||
                    nivel.equals("Selecione o nível de acesso")) {

                Toast.makeText(this, "Preencha todos os campos corretamente!",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Usuário salvo com sucesso!",
                    Toast.LENGTH_LONG).show();
        });
    }
}