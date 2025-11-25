package com.example.myapplication;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.AlertDialog;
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
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class CadastrarProdutoActivity extends AppCompatActivity {

    private EditText edtId, edtNome, edtQuantidade;
    private Spinner spCategoria;
    private ImageView imgProduto;
    private Button btnSalvarProduto;

    private Uri imagemUri;
    private ActivityResultLauncher<String> galeriaLauncher;
    private ActivityResultLauncher<Void> cameraLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.produto);

        inicializarComponentes();
        configurarSpinner();
        configurarBotaoSalvar();
        configurarLaunchers();
        configurarImagemProduto();
    }

    private void inicializarComponentes() {
        //edtId = findViewById(R.id.edtId);
        edtNome = findViewById(R.id.edtNome);
        edtQuantidade = findViewById(R.id.edtQuantidade);
        spCategoria = findViewById(R.id.spCategoria);
        imgProduto = findViewById(R.id.imgProduto);
        btnSalvarProduto = findViewById(R.id.btnSalvarProduto);
    }

    private void configurarSpinner() {
        String[] categorias = {
                "Selecione uma categoria",
                "Matéria-prima",
                "Peça acabada",
                "Insumo"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                categorias
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCategoria.setAdapter(adapter);
    }

    private void configurarLaunchers() {

        galeriaLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        imagemUri = uri;
                        imgProduto.setImageURI(uri);
                    }
                });

        cameraLauncher = registerForActivityResult(
                new ActivityResultContracts.TakePicturePreview(),
                bitmap -> {
                    if (bitmap != null) {
                        imgProduto.setImageBitmap(bitmap);
                    }
                });
    }

    private void configurarImagemProduto() {
        imgProduto.setOnClickListener(v -> {
            String[] opcoes = {"Câmera", "Galeria"};

            new AlertDialog.Builder(this)
                    .setTitle("Selecionar imagem")
                    .setItems(opcoes, (dialog, which) -> {
                        if (which == 0) {
                            abrirCamera();
                        } else {
                            abrirGaleria();
                        }
                    })
                    .show();
        });
    }

    private void abrirCamera() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                == PackageManager.PERMISSION_GRANTED) {
            cameraLauncher.launch(null);
        } else {
            requestPermissions(new String[]{Manifest.permission.CAMERA}, 10);
        }
    }

    private void abrirGaleria() {
        galeriaLauncher.launch("image/*");
    }

    @SuppressLint("SetTextI18n")
    private void configurarBotaoSalvar() {
        btnSalvarProduto.setOnClickListener(v -> {

            String id = edtId.getText().toString().trim();
            String nome = edtNome.getText().toString().trim();
            String quantidade = edtQuantidade.getText().toString().trim();
            String categoria = spCategoria.getSelectedItem().toString();

            if (id.isEmpty() || nome.isEmpty() || quantidade.isEmpty() ||
                    categoria.equals("Selecione uma categoria")) {

                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            Toast.makeText(this,
                    "Produto salvo com sucesso!",
                    Toast.LENGTH_LONG).show();
        });
    }
}