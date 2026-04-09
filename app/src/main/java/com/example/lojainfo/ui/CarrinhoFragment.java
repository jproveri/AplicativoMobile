package com.example.lojainfo.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lojainfo.R;
import com.example.lojainfo.adapter.CarrinhoAdapter;
import com.example.lojainfo.model.Carrinho;
import com.example.lojainfo.model.Produto;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.snackbar.Snackbar;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class CarrinhoFragment extends Fragment implements CarrinhoAdapter.OnCarrinhoItemListener {

    private RecyclerView recyclerView;
    private CarrinhoAdapter adapter;
    private TextView tvTotalCompra;
    private TextView tvCarrinhoVazio;
    private MaterialButton btnFinalizar;
    private List<Produto> itensCarrinho;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_carrinho, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        recyclerView = view.findViewById(R.id.rv_carrinho);
        tvTotalCompra = view.findViewById(R.id.tv_total_compra);
        tvCarrinhoVazio = view.findViewById(R.id.tv_carrinho_vazio);
        btnFinalizar = view.findViewById(R.id.btn_finalizar_compra);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        itensCarrinho = new ArrayList<>(Carrinho.getInstance().getItens());
        adapter = new CarrinhoAdapter(itensCarrinho, this);
        recyclerView.setAdapter(adapter);

        btnFinalizar.setOnClickListener(v -> finalizarCompra());

        atualizarTela();
    }

    private void atualizarTela() {
        itensCarrinho.clear();
        itensCarrinho.addAll(Carrinho.getInstance().getItens());
        adapter.notifyDataSetChanged();

        double total = Carrinho.getInstance().getTotal();
        tvTotalCompra.setText(String.format(Locale.getDefault(), "Total: R$ %.2f", total));

        if (Carrinho.getInstance().isEmpty()) {
            tvCarrinhoVazio.setVisibility(View.VISIBLE);
            recyclerView.setVisibility(View.GONE);
            btnFinalizar.setEnabled(false);
            btnFinalizar.setAlpha(0.5f);
        } else {
            tvCarrinhoVazio.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            btnFinalizar.setEnabled(true);
            btnFinalizar.setAlpha(1.0f);
        }
    }

    @Override
    public void onRemover(Produto produto) {
        Carrinho.getInstance().removerProduto(produto.getId());
        atualizarTela();
        if (getView() != null) {
            Snackbar.make(getView(), produto.getNome() + " removido do carrinho",
                    Snackbar.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onAumentarQuantidade(Produto produto) {
        Carrinho.getInstance().alterarQuantidade(produto.getId(), produto.getQuantidade() + 1);
        atualizarTela();
    }

    @Override
    public void onDiminuirQuantidade(Produto produto) {
        if (produto.getQuantidade() > 1) {
            Carrinho.getInstance().alterarQuantidade(produto.getId(), produto.getQuantidade() - 1);
            atualizarTela();
        } else {
            onRemover(produto);
        }
    }

    private void finalizarCompra() {
        if (Carrinho.getInstance().isEmpty()) {
            return;
        }

        Intent intent = new Intent(getActivity(), ConfirmacaoActivity.class);
        ArrayList<Produto> itensParaEnviar = new ArrayList<>(Carrinho.getInstance().getItens());
        intent.putExtra("itens_compra", (Serializable) itensParaEnviar);
        intent.putExtra("total_compra", Carrinho.getInstance().getTotal());
        startActivity(intent);
    }
}
