package com.example.lojainfo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lojainfo.R;
import com.example.lojainfo.model.Produto;
import com.google.android.material.button.MaterialButton;

import java.util.List;
import java.util.Locale;

public class ProdutoAdapter extends RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder> {

    private final List<Produto> produtos;
    private final OnProdutoClickListener listener;

    public interface OnProdutoClickListener {
        void onAdicionarCarrinho(Produto produto);
    }

    public ProdutoAdapter(List<Produto> produtos, OnProdutoClickListener listener) {
        this.produtos = produtos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ProdutoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produto, parent, false);
        return new ProdutoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProdutoViewHolder holder, int position) {
        Produto produto = produtos.get(position);
        holder.bind(produto);
    }

    @Override
    public int getItemCount() {
        return produtos.size();
    }

    class ProdutoViewHolder extends RecyclerView.ViewHolder {

        private final ImageView imgProduto;
        private final TextView tvNome;
        private final TextView tvPreco;
        private final MaterialButton btnAdicionar;

        ProdutoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduto = itemView.findViewById(R.id.img_produto);
            tvNome = itemView.findViewById(R.id.tv_nome_produto);
            tvPreco = itemView.findViewById(R.id.tv_preco_produto);
            btnAdicionar = itemView.findViewById(R.id.btn_adicionar_carrinho);
        }

        void bind(Produto produto) {
            imgProduto.setImageResource(produto.getImagemResId());
            tvNome.setText(produto.getNome());
            tvPreco.setText(String.format(Locale.getDefault(), "R$ %.2f", produto.getPreco()));
            btnAdicionar.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onAdicionarCarrinho(produto);
                }
            });
        }
    }
}
