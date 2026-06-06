package com.monster.controlador;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.modelo.PartidoFutbol;
import com.monster.modelo.ReporteVentas;
import com.monster.servicio.TicketPremiumServiceClient;
import com.monster.util.FacesUtils;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;

@Named
@RequestScoped
public class ReporteBean implements Serializable {
    
    private TicketPremiumServiceClient serviceClient;
    private int codigoPartido;
    private ReporteVentas reporte;
    private List<PartidoFutbol> partidosDisponibles;
    
    @Inject
    private PartidosBean partidosBean;
    
    @PostConstruct
    public void init() {
        serviceClient = new TicketPremiumServiceClient();
    }
    
    public void generarReporte() {
        if (codigoPartido <= 0) {
            FacesUtils.addErrorMessage("Ingrese un código de partido válido");
            return;
        }
        
        try {
            reporte = serviceClient.generarReporteVentas(codigoPartido);
            if (reporte == null) {
                FacesUtils.addErrorMessage("No se encontraron ventas para este partido");
            }
        } catch (Exception e) {
            FacesUtils.addErrorMessage("Error al generar reporte: " + e.getMessage());
        }
    }
    
    public void cargarPartidosParaReporte() {
        partidosBean.cargarPartidos();
        partidosDisponibles = partidosBean.getPartidos();
    }
    
    // Getters y Setters
    public int getCodigoPartido() {
        return codigoPartido;
    }
    
    public void setCodigoPartido(int codigoPartido) {
        this.codigoPartido = codigoPartido;
    }
    
    public ReporteVentas getReporte() {
        return reporte;
    }
    
    public List<PartidoFutbol> getPartidosDisponibles() {
        return partidosDisponibles;
    }
}
