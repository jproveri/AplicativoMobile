package com.example.lojainfo.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Carrinho implements Serializable {

    private static final long serialVersionUID = 1L;

    private static Carrinho instance;
    private final List<Produto> itens;

    private Carrinho() {
        itens = new ArrayList<>();
    }

    public static synchronized Carrinho getInstance() {
        if (instance == null) {
            instance = new Carrinho();
        }
        return instance;
    }

    public void adicionarProduto(Produto produto) {
        for (Produto p : itens) {
            if (p.getId() == produto.getId()) {
                p.setQuantidade(p.getQuantidade() + 1);
                return;
            }
        }
        Produto novo = new Produto(produto);
        novo.setQuantidade(1);
        itens.add(novo);
    }

    public void removerProduto(int id) {
        Iterator<Produto> iterator = itens.iterator();
        while (iterator.hasNext()) {
            Produto p = iterator.next();
            if (p.getId() == id) {
                iterator.remove();
                return;
            }
        }
    }

    public void alterarQuantidade(int id, int novaQuantidade) {
        if (novaQuantidade <= 0) {
            removerProduto(id);
            return;
        }
        for (Produto p : itens) {
            if (p.getId() == id) {
                p.setQuantidade(novaQuantidade);
                return;
            }
        }
    }

    public List<Produto> getItens() {
        return new ArrayList<>(itens);
    }

    public double getTotal() {
        double total = 0;
        for (Produto p : itens) {
            total += p.getTotalItem();
        }
        return total;
    }

    public int getQuantidadeTotal() {
        int total = 0;
        for (Produto p : itens) {
            total += p.getQuantidade();
        }
        return total;
    }

    public boolean isEmpty() {
        return itens.isEmpty();
    }

    public void limpar() {
        itens.clear();
    }
}
