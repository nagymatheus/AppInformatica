package com.example.appinformatica;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private final ArrayList<Produto> cesta = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.container_fragment, new ListagemFragment())
                    .commit();
        }

        ImageView btnCesta = findViewById(R.id.btnIrCesta);
        btnCesta.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, CestaActivity.class);
            intent.putParcelableArrayListExtra("lista_escolhida", cesta);
            startActivity(intent);
        });
    }

    public void adicionarCesta(Produto p) {
        cesta.add(p);

        Toast.makeText(this, p.getNome() + " adicionado à cesta!", Toast.LENGTH_SHORT).show();
    }
}