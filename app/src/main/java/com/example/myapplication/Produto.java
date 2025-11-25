// Produto.java (CORRIGIDO - não pode herdar de Activity!)
package com.example.myapplication;

public class Produto {
    private int id;
    private String nome;
    private String categoria;
    private int quantidade;
    private String imagemUri;

    public Produto(String nome, String categoria, int quantidade, String imagemUri) {
        this.nome = nome;
        this.categoria = categoria;
        this.quantidade = quantidade;
        this.imagemUri = imagemUri;
    }

    // Getters e Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNome() { return nome; }
    public String getCategoria() { return categoria; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public String getImagemUri() { return imagemUri; }
}