package com.example.myapplication;

import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ProdutoAdapter extends RecyclerView.Adapter<ProdutoAdapter.ProdutoViewHolder> {

    private final List<Produto> listaProdutos;
    private final List<Produto> listaFiltrada;

    public ProdutoAdapter(List<Produto> produtos) {
        this.listaProdutos = produtos;
        this.listaFiltrada = new ArrayList<>(produtos);
    }

    // ===================== INTERFACE DO CLIQUE =====================
    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    // Variável da classe pai (não estática)
    private OnItemClickListener onItemClickListener;

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.onItemClickListener = listener;
    }

    // ===================== VIEWHOLDER (estático) =====================
    public static class ProdutoViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProdutoItem;
        TextView tvNome, tvCategoria, tvQuantidade;

        // Recebe o listener do Adapter como parâmetro
        ProdutoViewHolder(@NonNull View itemView, OnItemClickListener listener) {
            super(itemView);
            imgProdutoItem = itemView.findViewById(R.id.imgProdutoItem);
            tvNome = itemView.findViewById(R.id.tvNome);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvQuantidade = itemView.findViewById(R.id.tvQuantidade);

            // Agora funciona perfeitamente!
            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                       listener.onItemClick(position);
                    }
                }
            });
        }
    }

    // ===================== MÉTODOS DO ADAPTER =====================
    @NonNull
    @Override
    public ProdutoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_produto, parent, false);
        // Passa o listener para o ViewHolder
        return new ProdutoViewHolder(view, onItemClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull ProdutoViewHolder holder, int position) {
        Produto produto = listaFiltrada.get(position);

        holder.tvNome.setText(produto.getNome());
        holder.tvCategoria.setText(produto.getCategoria());
        holder.tvQuantidade.setText("Quantidade: " + produto.getQuantidade());

        if (produto.getImagemUri() != null && !produto.getImagemUri().isEmpty()) {
            holder.imgProdutoItem.setImageURI(Uri.parse(produto.getImagemUri()));
        } else {
            holder.imgProdutoItem.setImageResource(android.R.drawable.ic_menu_gallery);
        }
    }

    @Override
    public int getItemCount() {
        return listaFiltrada.size();
    }

    public void filtrar(String texto) {
        listaFiltrada.clear();
        if (texto == null || texto.trim().isEmpty()) {
            listaFiltrada.addAll(listaProdutos);
        } else {
            String filtro = texto.toLowerCase().trim();
            for (Produto p : listaProdutos) {
                if (p.getNome().toLowerCase().contains(filtro)) {
                    listaFiltrada.add(p);
                }
            }
        }
        notifyDataSetChanged();
    }
    // Permite que a Activity pegue o produto da posição filtrada
    public Produto getItemFiltrado(int position) {
        if (position >= 0 && position < listaFiltrada.size()) {
            return listaFiltrada.get(position);
        }
        return null;
    }
}