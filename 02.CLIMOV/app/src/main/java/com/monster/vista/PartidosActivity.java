package com.monster.vista;

import ec.edu.monster.R;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.monster.controlador.PartidosController;
import com.monster.modelo.PartidoFutbol;
import com.monster.vista.adapter.PartidoAdapter;

public class PartidosActivity extends AppCompatActivity {
    
    private RecyclerView recyclerPartidos;
    private SwipeRefreshLayout swipeRefresh;
    private PartidosController controller;
    private PartidoAdapter adapter;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partidos);
        
        controller = new PartidosController();
        
        recyclerPartidos = findViewById(R.id.recyclerPartidos);
        swipeRefresh = findViewById(R.id.swipeRefresh);
        
        recyclerPartidos.setLayoutManager(new LinearLayoutManager(this));
        
        adapter = new PartidoAdapter(controller.getPartidos(), 
            (partido, position) -> {
                Intent intent = new Intent(this, CompraActivity.class);
                intent.putExtra("codigoPartido", partido.getCodigo());
                startActivity(intent);
            });
        recyclerPartidos.setAdapter(adapter);
        
        swipeRefresh.setOnRefreshListener(this::cargarPartidos);
        
        cargarPartidos();
    }
    
    private void cargarPartidos() {
        swipeRefresh.setRefreshing(true);
        
        new Thread(() -> {
            try {
                controller.cargarPartidos();
                runOnUiThread(() -> {
                    adapter.updateData(controller.getPartidos());
                    swipeRefresh.setRefreshing(false);
                    
                    if (controller.getPartidos().isEmpty()) {
                        Toast.makeText(this, "No hay partidos disponibles", 
                            Toast.LENGTH_SHORT).show();
                    }
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    swipeRefresh.setRefreshing(false);
                    Toast.makeText(this, "Error: " + e.getMessage(), 
                        Toast.LENGTH_LONG).show();
                });
            }
        }).start();
    }
}