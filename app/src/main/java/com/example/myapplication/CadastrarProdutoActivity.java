// CadastrarProdutoActivity.java
package com.example.myapplication;

import android.Manifest;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class CadastrarProdutoActivity extends AppCompatActivity {

    private EditText edtNome, edtQuantidade;
    private Spinner spCategoria;
    private ImageView imgProduto;
    private Button btnSalvarProduto;
    private Uri imagemUri;
    private DatabaseHelper db;

    private final ActivityResultLauncher<String> galeriaLauncher =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    imagemUri = uri;
                    imgProduto.setImageURI(uri);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.produto);

        db = new DatabaseHelper(this);

        edtNome = findViewById(R.id.edtNome);
        edtQuantidade = findViewById(R.id.edtQuantidade);
        spCategoria = findViewById(R.id.spCategoria);
        imgProduto = findViewById(R.id.imgProduto);
        btnSalvarProduto = findViewById(R.id.btnSalvarProduto);

        configurarSpinner();
        configurarImagem();
        configurarBotaoSalvar();
    }

    private void configurarSpinner() {
        String[] categorias = {"Selecione uma categoria", "Matéria-prima", "Peça acabada", "Insumo"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, categorias);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adapter);
    }

    private void configurarImagem() {
        imgProduto.setOnClickListener(v -> {
            String[] opcoes = {"Câmera", "Galeria"};
            new AlertDialog.Builder(this)
                    .setTitle("Selecionar imagem")
                    .setItems(opcoes, (dialog, which) -> {
                        if (which == 0) abrirCamera();
                        else abrirGaleria();
                    })
                    .show();
        });
    }

    private void abrirCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            // Para simplificar o trabalho escolar, vamos só usar a galeria
            Toast.makeText(this, "Use a galeria para selecionar a foto", Toast.LENGTH_LONG).show();
            abrirGaleria();
        } else {
            requestPermissions(new String[]{Manifest.permission.CAMERA}, 100);
        }
    }

    private void abrirGaleria() {
        galeriaLauncher.launch("image/*");
    }

    private void configurarBotaoSalvar() {
        btnSalvarProduto.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String quantidadeStr = edtQuantidade.getText().toString().trim();
            String categoria = spCategoria.getSelectedItem().toString();

            if (nome.isEmpty() || quantidadeStr.isEmpty() ||
                    categoria.equals("Selecione uma categoria")) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            int quantidade = Integer.parseInt(quantidadeStr);
            String uriString = (imagemUri != null) ? imagemUri.toString() : null;

            boolean sucesso = db.inserirProduto(nome, categoria, quantidade, uriString);

            if (sucesso) {
                Toast.makeText(this, "Produto cadastrado com sucesso!", Toast.LENGTH_LONG).show();
                limparCampos();
            } else {
                Toast.makeText(this, "Erro ao salvar produto", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void limparCampos() {
        edtNome.setText("");
        edtQuantidade.setText("");
        spCategoria.setSelection(0);
        imgProduto.setImageResource(android.R.color.black);
        imagemUri = null;
    }
}