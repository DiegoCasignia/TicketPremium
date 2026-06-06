package com.monster.vista;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import com.monster.R;

public class MainActivity extends AppCompatActivity {
    
    private Button btnPartidos, btnReporte;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        
        btnPartidos = findViewById(R.id.btnPartidos);
        btnReporte = findViewById(R.id.btnReporte);
        
        btnPartidos.setOnClickListener(v -> {
            startActivity(new Intent(this, PartidosActivity.class));
        });
        
        btnReporte.setOnClickListener(v -> {
            startActivity(new Intent(this, ReporteActivity.class));
        });
    }
}