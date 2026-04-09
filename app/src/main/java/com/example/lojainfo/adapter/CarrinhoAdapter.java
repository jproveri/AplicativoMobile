package com.example.lojainfo.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lojainfo.R;
import com.example.lojainfo.model.Produto;

import java.util.List;
import java.util.Locale;

public class CarrinhoAdapter extends RecyclerView.Adapter<CarrinhoAdapter.CarrinhoViewHolder> {

    private final List<Produto> itens;
    private final OnCarrinhoItemListener listener;

    public interface OnCarrinhoItemListener {
        void onRemover(Produto produto);
        void onAumentarQuantidade(Produto produto);
        void onDiminuirQuantidade(Produto produto);
    }

    public CarrinhoAdapter(List<Produto> itens, OnCarrinhoItemListener listener) {
        this.itens = itens;
        this.listener = listener;
    }

    @NonNull
    @Override
    public CarrinhoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_carrinho, parent, false);
        return new CarrinhoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CarrinhoViewHolder holder, int position) {
        Produto produto = itens.get(position);
        holder.bind(produto);
    }

    @Override
    public int getItemCount() {
        return itens.size();
    }

    public void atualizarItens(List<Produto> novosItens) {
        itens.clear();
        itens.addAll(novosItens);
        notifyDataSetChanged();
    }

    class CarrinhoViewHolder extends RecyclerView.ViewHolder {

        private final ImageView imgProduto;
        private final TextView tvNome;
        private final TextView tvPrecoUnitario;
        private final TextView tvQuantidade;
        private final TextView tvTotalItem;
        private final ImageButton btnAumentar;
        private final ImageButton btnDiminuir;
        private final ImageButton btnRemover;

        CarrinhoViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProduto = itemView.findViewById(R.id.img_carrinho_produto);
            tvNome = itemView.findViewById(R.id.tv_carrinho_nome);
            tvPrecoUnitario = itemView.findViewById(R.id.tv_carrinho_preco_unitario);
            tvQuantidade = itemView.findViewById(R.id.tv_carrinho_quantidade);
            tvTotalItem = itemView.findViewById(R.id.tv_carrinho_total_item);
            btnAumentar = itemView.findViewById(R.id.btn_aumentar);
            btnDiminuir = itemView.findViewById(R.id.btn_diminuir);
            btnRemover = itemView.findViewById(R.id.btn_remover);
        }

        void bind(Produto produto) {
            imgProduto.setImageResource(produto.getImagemResId());
            tvNome.setText(produto.getNome());
            tvPrecoUnitario.setText(String.format(Locale.getDefault(), "R$ %.2f", produto.getPreco()));
            tvQuantidade.setText(String.valueOf(produto.getQuantidade()));
            tvTotalItem.setText(String.format(Locale.getDefault(), "R$ %.2f", produto.getTotalItem()));

            btnAumentar.setOnClickListener(v -> {
                if (listener != null) listener.onAumentarQuantidade(produto);
            });

            btnDiminuir.setOnClickListener(v -> {
                if (listener != null) listener.onDiminuirQuantidade(produto);
            });

            btnRemover.setOnClickListener(v -> {
                if (listener != null) listener.onRemover(produto);
            });
        }
    }
}
