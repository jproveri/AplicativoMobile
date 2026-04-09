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

import java.util.List;
import java.util.Locale;

public class ResumoAdapter extends RecyclerView.Adapter<ResumoAdapter.ResumoViewHolder> {

    private final List<Produto> itens;

    public ResumoAdapter(List<Produto> itens) {
        this.itens = itens;
    }

    @NonNull
    @Override
    public ResumoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_resumo, parent, false);
        return new ResumoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ResumoViewHolder holder, int position) {
        Produto produto = itens.get(position);
        holder.bind(produto);
    }

    @Override
    public int getItemCount() {
        return itens.size();
    }

    static class ResumoViewHolder extends RecyclerView.ViewHolder {

        private final ImageView imgProduto;
        private final TextView tvNome;
        private final TextView tvQuantidade;
        private final TextView tvTotalItem;

        ResumoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduto = itemView.findViewById(R.id.img_resumo_produto);
            tvNome = itemView.findViewById(R.id.tv_resumo_nome);
            tvQuantidade = itemView.findViewById(R.id.tv_resumo_quantidade);
            tvTotalItem = itemView.findViewById(R.id.tv_resumo_total_item);
        }

        void bind(Produto produto) {
            imgProduto.setImageResource(produto.getImagemResId());
            tvNome.setText(produto.getNome());
            tvQuantidade.setText(String.format(Locale.getDefault(), "Qtd: %d", produto.getQuantidade()));
            tvTotalItem.setText(String.format(Locale.getDefault(), "R$ %.2f", produto.getTotalItem()));
        }
    }
}
