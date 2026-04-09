package com.example.appinformatica;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class CestaActivity extends AppCompatActivity {

    private ArrayList<Produto> itensEscolhidos;
    private Button btnFinalizar;
    private TextView txtCestaVazia;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cesta);

        itensEscolhidos = getIntent().getParcelableArrayListExtra("lista_escolhida");
        if (itensEscolhidos == null) {
            itensEscolhidos = new ArrayList<>();
        }

        btnFinalizar = findViewById(R.id.btnFinalizar);
        txtCestaVazia = findViewById(R.id.txtCestaVazia);
        RecyclerView rv = findViewById(R.id.recyclerCesta);
        rv.setLayoutManager(new LinearLayoutManager(this));

        ProdutoAdapter adapter = new ProdutoAdapter(itensEscolhidos, true, new ProdutoAdapter.OnItemClickListener() {
            @Override
            public void onButtonClick(Produto produto) {}

            @Override
            public void onRemoveClick(Produto produto) {
                itensEscolhidos.remove(produto);
                rv.getAdapter().notifyDataSetChanged();
                atualizarBotaoFinalizar();
                Toast.makeText(CestaActivity.this, "Removido: " + produto.getNome(), Toast.LENGTH_SHORT).show();
            }
        });

        rv.setAdapter(adapter);
        atualizarBotaoFinalizar();

        findViewById(R.id.btnContinuarComprando).setOnClickListener(v -> finish());

        btnFinalizar.setOnClickListener(v -> {
            Intent intent = new Intent(CestaActivity.this, ConfirmacaoActivity.class);
            startActivity(intent);
        });
    }

    private void atualizarBotaoFinalizar() {
        if (itensEscolhidos.isEmpty()) {
            btnFinalizar.setText("Cesta Vazia");
            btnFinalizar.setEnabled(false);
            btnFinalizar.setAlpha(0.5f);

            txtCestaVazia.setVisibility(View.VISIBLE);

        } else {
            btnFinalizar.setText("Finalizar Compra");
            btnFinalizar.setEnabled(true);
            btnFinalizar.setAlpha(1.0f);

            txtCestaVazia.setVisibility(View.GONE);        }
    }
}