package com.example.lojainfo.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.lojainfo.R;
import com.example.lojainfo.adapter.ResumoAdapter;
import com.example.lojainfo.model.Carrinho;
import com.example.lojainfo.model.Produto;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ConfirmacaoActivity extends AppCompatActivity {

    @Override
    @SuppressWarnings("unchecked")
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmacao);

        Toolbar toolbar = findViewById(R.id.toolbar_confirmacao);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Confirmação");
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        RecyclerView rvResumo = findViewById(R.id.rv_resumo);
        TextView tvTotalResumo = findViewById(R.id.tv_total_resumo);
        TextView tvMensagemSucesso = findViewById(R.id.tv_mensagem_sucesso);
        MaterialButton btnVoltarInicio = findViewById(R.id.btn_voltar_inicio);

        List<Produto> itens = new ArrayList<>();
        double total = 0;

        if (getIntent() != null) {
            Object extras = getIntent().getSerializableExtra("itens_compra");
            if (extras instanceof ArrayList) {
                itens = (ArrayList<Produto>) extras;
            }
            total = getIntent().getDoubleExtra("total_compra", 0);
        }

        rvResumo.setLayoutManager(new LinearLayoutManager(this));
        ResumoAdapter adapter = new ResumoAdapter(itens);
        rvResumo.setAdapter(adapter);

        tvTotalResumo.setText(String.format(Locale.getDefault(), "Total da Compra: R$ %.2f", total));
        tvMensagemSucesso.setText("✓ Compra realizada com sucesso!");

        Toast.makeText(this, "Compra finalizada com sucesso!", Toast.LENGTH_LONG).show();

        btnVoltarInicio.setOnClickListener(v -> {
            Carrinho.getInstance().limpar();
            Intent intent = new Intent(ConfirmacaoActivity.this, MainActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
