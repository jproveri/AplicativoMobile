package com.example.lojainfo.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.lojainfo.R;
import com.example.lojainfo.model.Carrinho;

public class MainActivity extends AppCompatActivity {

    private TextView tvBadgeCarrinho;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Toolbar toolbar = findViewById(R.id.toolbar_main);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("Loja Info");
        }

        if (savedInstanceState == null) {
            getSupportFragmentManager()
                    .beginTransaction()
                    .replace(R.id.fragment_container_main, new ProdutoListFragment())
                    .commit();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        atualizarBadgeCarrinho();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        MenuItem menuItem = menu.findItem(R.id.action_carrinho);
        View actionView = menuItem.getActionView();
        if (actionView != null) {
            tvBadgeCarrinho = actionView.findViewById(R.id.tv_badge_count);
            actionView.setOnClickListener(v -> abrirCarrinho());
            atualizarBadgeCarrinho();
        }
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_carrinho) {
            abrirCarrinho();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void abrirCarrinho() {
        Intent intent = new Intent(this, CarrinhoActivity.class);
        startActivity(intent);
    }

    public void atualizarBadgeCarrinho() {
        if (tvBadgeCarrinho != null) {
            int qtd = Carrinho.getInstance().getQuantidadeTotal();
            if (qtd > 0) {
                tvBadgeCarrinho.setVisibility(View.VISIBLE);
                tvBadgeCarrinho.setText(String.valueOf(qtd));
            } else {
                tvBadgeCarrinho.setVisibility(View.GONE);
            }
        }
    }
}
