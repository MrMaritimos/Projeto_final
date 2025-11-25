package com.example.myapplication;

import androidx.appcompat.app.AppCompatActivity;

public class Produto extends AppCompatActivity {
    private String nome;
    private String categoria;
    private int quantidade;
    private String imagemUri; // Armazena o Uri como String (ex: uri.toString())
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public Produto(String nome, String categoria, int quantidade, String imagemUri) {
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.imagemUri = imagemUri;

    }

    // Getters
    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public int getQuantidade() { return quantidade; }
    public String getImagemUri() { return imagemUri; }
}