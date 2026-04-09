package com.example.appinformatica;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.appinformatica.MainActivity;
import com.example.appinformatica.R;

import java.util.ArrayList;
import java.util.List;

public class ListagemFragment extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_listagem, container, false);


        RecyclerView rv = view.findViewById(R.id.recyclerProdutos);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));


        List<Produto> lista = new ArrayList<>();

// R.drawable.nome_da_foto faz a mágica acontecer
        lista.add(new Produto("Monitor LED 24", 950.00, R.drawable.monitor));
        lista.add(new Produto("Teclado Mecânico", 320.00, R.drawable.teclado));
        lista.add(new Produto("Mouse Multifunções", 150.00, R.drawable.mouse));
        lista.add(new Produto("Headset HyperX", 450.00, R.drawable.headset));
        lista.add(new Produto("Fonte 650W", 500.00, R.drawable.fonte));
        lista.add(new Produto("Placa de Vídeo RX 7600", 2800.00, R.drawable.placadevideo));
        lista.add(new Produto("Iphone 17", 950.00, R.drawable.iphone));
        lista.add(new Produto("Iphone 17 PRO", 320.00, R.drawable.iphone2));
        lista.add(new Produto("Macbook", 150.00, R.drawable.macbook));
        lista.add(new Produto("Memória RAM 8gb 3200mhz", 450.00, R.drawable.memoriaram));
        lista.add(new Produto("Mouse Gamer RGB", 500.00, R.drawable.mousergb));
        lista.add(new Produto("Placa de Vídeo 5070", 2800.00, R.drawable.placadevideo2));
        lista.add(new Produto("Projetor 8k", 950.00, R.drawable.projetor));
        lista.add(new Produto("PS5", 320.00, R.drawable.ps5));
        lista.add(new Produto("SmartWatch", 150.00, R.drawable.smartwatch));
        lista.add(new Produto("Nintendo Switch", 450.00, R.drawable.nintendo));
        lista.add(new Produto("WaterCooler", 500.00, R.drawable.watercooler));

        ProdutoAdapter adapter = new ProdutoAdapter(lista, false, new ProdutoAdapter.OnItemClickListener() {
            @Override
            public void onButtonClick(Produto p) {
                if (getActivity() instanceof MainActivity) {
                    ((MainActivity) getActivity()).adicionarCesta(p);
                }
            }

            @Override
            public void onRemoveClick(Produto p) {

            }
        });

        rv.setAdapter(adapter);

        return view;
    }
}