package com.example.lojainfo.model;

import java.io.Serializable;

public class Produto implements Serializable {

    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;
    private double preco;
    private int imagemResId;
    private int quantidade;

    public Produto(int id, String nome, double preco, int imagemResId) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.imagemResId = imagemResId;
        this.quantidade = 1;
    }

    public Produto(Produto outro) {
        this.id = outro.id;
        this.nome = outro.nome;
        this.preco = outro.preco;
        this.imagemResId = outro.imagemResId;
        this.quantidade = outro.quantidade;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getImagemResId() {
        return imagemResId;
    }

    public void setImagemResId(int imagemResId) {
        this.imagemResId = imagemResId;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    public double getTotalItem() {
        return preco * quantidade;
    }
}
