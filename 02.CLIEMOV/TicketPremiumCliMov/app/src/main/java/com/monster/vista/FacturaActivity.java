package com.monster.vista;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.monster.R;
import com.monster.controlador.CompraController;
import com.monster.modelo.Factura;

public class FacturaActivity extends AppCompatActivity {
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_factura);
        
        // Obtener factura del controlador (singleton o intent)
        CompraController controller = new CompraController();
        Factura factura = controller.getFactura();
        
        if (factura != null) {
            mostrarFactura(factura);
        }
    }
    
    private void mostrarFactura(Factura factura) {
        TextView tvFactura = findViewById(R.id.tvFactura);
        
        StringBuilder sb = new StringBuilder();
        sb.append("FACTURA DE COMPRA\n");
        sb.append("═══════════════════════\n\n");
        sb.append("Nº: ").append(factura.getNumeroFactura()).append("\n");
        sb.append("Fecha: ").append(factura.getFechaEmision()).append("\n");
        sb.append("Partido: ").append(factura.getPartido()).append("\n\n");
        sb.append("DETALLE:\n");
        sb.append("───────────────────────────\n");
        
        for (Factura.DetalleFactura df : factura.getDetallesFactura()) {
            sb.append(String.format("%-12s %3d x $%7.2f = $%8.2f\n",
                df.getLocalidad(), df.getCantidad(),
                df.getPrecioUnitario(), df.getSubtotal()));
        }
        
        sb.append("───────────────────────────\n");
        sb.append(String.format("Subtotal:        $%8.2f\n", factura.getSubtotal()));
        sb.append(String.format("IVA (12%%):       $%8.2f\n", factura.getIva()));
        sb.append(String.format("TOTAL:           $%8.2f\n", factura.getTotal()));
        sb.append("\n¡Gracias por su compra!");
        
        tvFactura.setText(sb.toString());
    }
}