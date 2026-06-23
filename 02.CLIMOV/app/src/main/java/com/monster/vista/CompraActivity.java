package com.monster.vista;

import ec.edu.monster.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.monster.controlador.CompraController;
import com.monster.controlador.PartidosController;
import com.monster.modelo.Factura;
import com.monster.vista.adapter.CarritoAdapter;
import com.monster.vista.adapter.LocalidadAdapter;
import java.math.BigDecimal;

public class CompraActivity extends AppCompatActivity {
    
    private CompraController compraController;
    private PartidosController partidosController;
    
    private TextView tvPartidoInfo, tvSubtotal, tvIva, tvTotal;
    private Spinner spinnerLocalidad;
    private EditText etCantidad;
    private Button btnAgregar, btnConfirmar;
    private RecyclerView recyclerLocalidades, recyclerCarrito;
    private LocalidadAdapter localidadAdapter;
    private CarritoAdapter carritoAdapter;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_compra);
        
        compraController = new CompraController();
        partidosController = new PartidosController();
        
        inicializarVistas();
        configurarRecyclers();
        cargarDatosPartido();
    }
    
    private void inicializarVistas() {
        tvPartidoInfo = findViewById(R.id.tvPartidoInfo);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvIva = findViewById(R.id.tvIva);
        tvTotal = findViewById(R.id.tvTotal);
        spinnerLocalidad = findViewById(R.id.spinnerLocalidad);
        etCantidad = findViewById(R.id.etCantidad);
        btnAgregar = findViewById(R.id.btnAgregar);
        btnConfirmar = findViewById(R.id.btnConfirmar);
        recyclerLocalidades = findViewById(R.id.recyclerLocalidades);
        recyclerCarrito = findViewById(R.id.recyclerCarrito);
        
        btnAgregar.setOnClickListener(v -> agregarAlCarrito());
        btnConfirmar.setOnClickListener(v -> confirmarCompra());
    }
    
    private void configurarRecyclers() {
        recyclerLocalidades.setLayoutManager(new LinearLayoutManager(this));
        localidadAdapter = new LocalidadAdapter(compraController.getLocalidades());
        recyclerLocalidades.setAdapter(localidadAdapter);
        
        recyclerCarrito.setLayoutManager(new LinearLayoutManager(this));
        carritoAdapter = new CarritoAdapter(compraController.getItemsCarrito(), 
            position -> {
                compraController.eliminarDelCarrito(position);
                actualizarCarrito();
            });
        recyclerCarrito.setAdapter(carritoAdapter);
    }
    
    private void cargarDatosPartido() {
        int codigoPartido = getIntent().getIntExtra("codigoPartido", -1);
        if (codigoPartido == -1) {
            Toast.makeText(this, "Código de partido inválido", Toast.LENGTH_LONG).show();
            finish();
            return;
        }

        new Thread(() -> {
            try {
                partidosController.cargarPartidos();
                for (com.monster.modelo.PartidoFutbol p : partidosController.getPartidos()) {
                    if (p.getCodigo() != null && p.getCodigo().equals(codigoPartido)) {
                        compraController.setPartido(p);
                        break;
                    }
                }

                if (compraController.getPartido() == null) {
                    System.err.println("No se encontró partido con código " + codigoPartido + ". Partidos cargados: " + partidosController.getPartidos().size());
                }

                compraController.cargarLocalidades();

                runOnUiThread(() -> {
                    if (compraController.getPartido() == null) {
                        Toast.makeText(this, "No se encontró el partido seleccionado", Toast.LENGTH_LONG).show();
                        finish();
                        return;
                    }

                    tvPartidoInfo.setText(String.format("%s vs %s\n%s - %s",
                        compraController.getPartido().getEquipoLocal(),
                        compraController.getPartido().getEquipoVisitante(),
                        compraController.getPartido().getFechaStr(),
                        compraController.getPartido().getLugar()));

                    localidadAdapter.updateData(compraController.getLocalidades());

                    String[] localidadesArr = new String[compraController.getLocalidades().size()];
                    for (int i = 0; i < localidadesArr.length; i++) {
                        localidadesArr[i] = compraController.getLocalidades().get(i).getCodigoLocalidad();
                    }
                    ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                        android.R.layout.simple_spinner_item, localidadesArr);
                    spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                    spinnerLocalidad.setAdapter(spinnerAdapter);

                    btnAgregar.setEnabled(localidadesArr.length > 0);
                    if (localidadesArr.length == 0) {
                        Toast.makeText(this, "No hay localidades disponibles para este partido", Toast.LENGTH_LONG).show();
                    }
                    actualizarTotales();
                });
            } catch (Exception e) {
                runOnUiThread(() -> {
                    Toast.makeText(this, "Error al cargar datos: " + e.getMessage(), Toast.LENGTH_LONG).show();
                    finish();
                });
            }
        }).start();
    }

    private void agregarAlCarrito() {
        String localidad = spinnerLocalidad.getSelectedItem().toString();
        int cantidad;
        
        try {
            cantidad = Integer.parseInt(etCantidad.getText().toString());
        } catch (NumberFormatException e) {
            cantidad = 0;
        }
        
        String resultado = compraController.agregarAlCarrito(localidad, cantidad);
        Toast.makeText(this, resultado, Toast.LENGTH_SHORT).show();
        actualizarCarrito();
        etCantidad.setText("1");
    }
    
    private void actualizarCarrito() {
        carritoAdapter.updateData(compraController.getItemsCarrito());
        actualizarTotales();
    }
    
    private void actualizarTotales() {
        tvSubtotal.setText(String.format("$%.2f", compraController.getSubtotal()));
        tvIva.setText(String.format("$%.2f", compraController.getIva()));
        tvTotal.setText(String.format("$%.2f", compraController.getTotal()));
    }
    
    private void confirmarCompra() {
        if (compraController.getItemsCarrito().isEmpty()) {
            Toast.makeText(this, "El carrito está vacío", Toast.LENGTH_SHORT).show();
            return;
        }

        new Thread(() -> {
            Factura factura = compraController.confirmarCompra();
            runOnUiThread(() -> {
                if (factura != null) {
                    Intent intent = new Intent(this, FacturaActivity.class);
                    intent.putExtra("factura", factura);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(this, "Error al procesar la compra", 
                        Toast.LENGTH_LONG).show();
                }
            });
        }).start();
    }
}