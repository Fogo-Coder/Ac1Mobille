package com.example.progamaoandroid;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivityAC1 extends AppCompatActivity {

    private EditText etTitulo, etAutor;
    private CheckBox cbLido;
    private Button btnAdicionar;
    private ListView listViewLivros;
    private ArrayList<String> listaLivros;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_ac1);


        etTitulo = findViewById(R.id.etTitulo);
        etAutor = findViewById(R.id.etAutor);
        cbLido = findViewById(R.id.cbLido);
        btnAdicionar = findViewById(R.id.btnAdicionar);
        listViewLivros = findViewById(R.id.listViewListadeLivros);


        listaLivros = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaLivros);
        listViewLivros.setAdapter(adapter);


        btnAdicionar.setOnClickListener(v -> {
            String titulo = etTitulo.getText().toString().trim();
            String autor = etAutor.getText().toString().trim();
            boolean lido = cbLido.isChecked();

            if (titulo.isEmpty() || autor.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos!", Toast.LENGTH_SHORT).show();
                return;
            }

            String status = lido ? "LIDO" : "NÃO LIDO";
            String infoLivro = "Título: " + titulo + "\nAutor: " + autor + "\nStatus: " + status;
            listaLivros.add(infoLivro);
            adapter.notifyDataSetChanged();

            // Limpa os campos após adicionar
            etTitulo.setText("");
            etAutor.setText("");
            cbLido.setChecked(false);
        });
    }
}

