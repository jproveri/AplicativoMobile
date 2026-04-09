package com.example.lojainfo.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lojainfo.R;
import com.example.lojainfo.adapter.ProdutoAdapter;
import com.example.lojainfo.model.Carrinho;
import com.example.lojainfo.model.Produto;
import com.google.android.material.snackbar.Snackbar;

import java.util.ArrayList;
import java.util.List;

public class ProdutoListFragment extends Fragment implements ProdutoAdapter.OnProdutoClickListener {

    private RecyclerView recyclerView;
    private ProdutoAdapter adapter;
    private List<Produto> listaProdutos;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_produto_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.rv_produtos);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 2));

        listaProdutos = carregarProdutos();
        adapter = new ProdutoAdapter(listaProdutos, this);
        recyclerView.setAdapter(adapter);
    }

    private List<Produto> carregarProdutos() {
        List<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto(1, "Notebook Gamer", 4599.99, R.drawable.ic_notebook));
        produtos.add(new Produto(2, "Notebook Ultrabook", 3299.90, R.drawable.ic_notebook));
        produtos.add(new Produto(3, "Mouse Sem Fio", 89.90, R.drawable.ic_mouse));
        produtos.add(new Produto(4, "Mouse Gamer RGB", 199.90, R.drawable.ic_mouse));
        produtos.add(new Produto(5, "Teclado Mecânico", 349.90, R.drawable.ic_teclado));
        produtos.add(new Produto(6, "Teclado Wireless", 159.90, R.drawable.ic_teclado));
        produtos.add(new Produto(7, "Monitor 24\" Full HD", 899.90, R.drawable.ic_monitor));
        produtos.add(new Produto(8, "Monitor 27\" 4K", 1899.90, R.drawable.ic_monitor));
        return produtos;
    }

    @Override
    public void onAdicionarCarrinho(Produto produto) {
        Carrinho.getInstance().adicionarProduto(produto);

        if (getActivity() instanceof MainActivity) {
            ((MainActivity) getActivity()).atualizarBadgeCarrinho();
        }

        if (getView() != null) {
            Snackbar.make(getView(), produto.getNome() + " adicionado ao carrinho",
                    Snackbar.LENGTH_SHORT).show();
        }
    }
}
