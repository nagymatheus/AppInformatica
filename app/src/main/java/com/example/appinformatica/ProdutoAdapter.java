package com.example.appinformatica;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appinformatica.R;

import java.util.List;

public class ProdutoAdapter extends RecyclerView.Adapter<ProdutoAdapter.ViewHolder> {
    private List<Produto> lista;
    private OnItemClickListener listener;
    private boolean mostrarBotaoRemover;

    public interface OnItemClickListener {
        void onButtonClick(Produto produto);
        void onRemoveClick(Produto produto);
    }

    public ProdutoAdapter(List<Produto> lista, boolean mostrarBotaoRemover, OnItemClickListener listener) {
        this.lista = lista;
        this.mostrarBotaoRemover = mostrarBotaoRemover;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_produto, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Produto p = lista.get(position);

        holder.nome.setText(p.getNome());
        holder.preco.setText(String.format("R$ %.2f", p.getPreco()));
        holder.img.setImageResource(p.getImagemResId());

        if (mostrarBotaoRemover) {
            holder.btnRemover.setVisibility(View.VISIBLE);
            holder.btnAdicionar.setVisibility(View.GONE);
        } else {
            holder.btnRemover.setVisibility(View.GONE);
            holder.btnAdicionar.setVisibility(View.VISIBLE);
        }

        holder.btnAdicionar.setOnClickListener(v -> listener.onButtonClick(p));
        holder.btnRemover.setOnClickListener(v -> listener.onRemoveClick(p));
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder {
        TextView nome, preco;
        ImageView img;
        Button btnAdicionar, btnRemover;

        public ViewHolder(View v) {
            super(v);
            nome = v.findViewById(R.id.txtNome);
            preco = v.findViewById(R.id.txtPreco);
            img = v.findViewById(R.id.imgProduto);
            btnAdicionar = v.findViewById(R.id.btnAdicionar);
            btnRemover = v.findViewById(R.id.btnRemover);
        }
    }
}