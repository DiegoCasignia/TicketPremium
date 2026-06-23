package com.monster.vista;

import ec.edu.monster.R;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import com.monster.controlador.ReporteController;
import com.monster.modelo.ReporteVentas;
import java.util.List;

public class ReporteActivity extends AppCompatActivity {
    
    private EditText etCodigoPartido;
    private Button btnGenerar;
    private TextView tvResultado;
    private ReporteController controller;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_reporte);
        
        controller = new ReporteController();
        
        etCodigoPartido = findViewById(R.id.etCodigoPartido);
        btnGenerar = findViewById(R.id.btnGenerar);
        tvResultado = findViewById(R.id.tvResultado);
        
        btnGenerar.setOnClickListener(v -> generarReporte());
    }
    
    private void generarReporte() {
        try {
            int codigo = Integer.parseInt(etCodigoPartido.getText().toString());
            
            new Thread(() -> {
                ReporteVentas reporte = controller.generarReporte(codigo);
                runOnUiThread(() -> {
                    if (reporte != null) {
                        mostrarReporte(reporte);
                    } else {
                        tvResultado.setText("No se encontraron ventas.");
                    }
                });
            }).start();
            
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Ingrese un código válido", Toast.LENGTH_SHORT).show();
        }
    }
    
    private void mostrarReporte(ReporteVentas reporte) {
        StringBuilder sb = new StringBuilder();
        sb.append("RESUMEN DE VENTAS\n");
        sb.append("═══════════════════════\n\n");
        sb.append("Partido: ").append(reporte.getPartido()).append("\n");
        sb.append("Fecha: ").append(reporte.getFecha()).append("\n\n");
        sb.append("───────────────────────────\n");
        sb.append(String.format("%-12s %8s %12s\n", "Localidad", "Vendidos", "Recaudado"));
        sb.append("───────────────────────────\n");

        List<ReporteVentas.ResumenLocalidad> resumen = reporte.getResumenLocalidades();
        if (resumen == null || resumen.isEmpty()) {
            sb.append("No hay ventas por localidad registradas.\n");
        } else {
            for (ReporteVentas.ResumenLocalidad rl : resumen) {
                sb.append(String.format("%-12s %8d $%11.2f\n",
                    rl.getLocalidad(), rl.getVendidos(), rl.getTotalRecaudado()));
            }
        }
        
        sb.append("───────────────────────────\n");
        sb.append(String.format("TOTAL VENDIDOS:    %8d\n", reporte.getTotalVendidos()));
        sb.append(String.format("TOTAL RECAUDADO:   $%8.2f\n", reporte.getTotalRecaudado()));

        sb.append("\n\nDETALLE DE VENTAS POR COMPRADOR\n");
        sb.append("═══════════════════════════════════\n\n");
        sb.append(String.format("%-16s %-12s %-10s %-12s %5s %-8s %10s\n",
            "Nombre", "Telefono", "Cedula", "Localidad", "Cant.", "Asientos", "Subtotal"));
        sb.append("─────────────────────────────────────────────────────────────────────\n");

        List<ReporteVentas.DetalleVenta> detalles = reporte.getDetalleVentas();
        if (detalles == null || detalles.isEmpty()) {
            sb.append("No hay detalle de ventas por comprador.\n");
        } else {
            for (ReporteVentas.DetalleVenta dv : detalles) {
                sb.append(String.format("%-16s %-12s %-10s %-12s %5d %-8s $%8.2f\n",
                    dv.getNombre(), dv.getTelefono(), dv.getCedula(),
                    dv.getLocalidad(), dv.getCantidad(), dv.getAsientos(), dv.getSubtotal()));
            }
        }
        sb.append("─────────────────────────────────────────────────────────────────────\n");
        
        tvResultado.setText(sb.toString());
    }
}