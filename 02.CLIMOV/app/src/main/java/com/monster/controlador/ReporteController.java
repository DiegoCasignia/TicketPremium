package com.monster.controlador;

import com.monster.modelo.ReporteVentas;
import com.monster.servicio.TicketPremiumServiceClient;

public class ReporteController {
    
    private final TicketPremiumServiceClient serviceClient;
    private ReporteVentas reporte;
    
    public ReporteController() {
        this.serviceClient = new TicketPremiumServiceClient();
    }
    
    public ReporteVentas generarReporte(int codigoPartido) {
        reporte = serviceClient.generarReporteVentas(codigoPartido);
        return reporte;
    }
    
    public ReporteVentas getReporte() {
        return reporte;
    }
}