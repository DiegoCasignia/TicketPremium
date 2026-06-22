package com.monster.controlador;

/**
 *
 * @author DiegoCasignia
 */

import com.monster.modelo.PartidoFutbol;
import com.monster.servicio.TicketPremiumServiceClient;
import com.monster.util.FacesUtils;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named
@SessionScoped
public class PartidosBean implements Serializable {
    
    private List<PartidoFutbol> partidos;
    private TicketPremiumServiceClient serviceClient;
    private PartidoFutbol partidoSeleccionado;
    
    @PostConstruct
    public void init() {
        serviceClient = new TicketPremiumServiceClient();
        partidos = new ArrayList<>();
        cargarPartidos();
    }
    
    public void cargarPartidos() {
        try {
            partidos = serviceClient.consultarPartidosDisponibles();
            if (partidos == null) {
                partidos = new ArrayList<>();
            }
            FacesUtils.addInfoMessage("Partidos cargados: " + partidos.size());
        } catch (Exception e) {
            FacesUtils.addErrorMessage("Error al cargar partidos: " + e.getMessage());
            partidos = new ArrayList<>();
        }
    }
    
    public String seleccionarPartido(PartidoFutbol partido) {
        this.partidoSeleccionado = partido;
        return "/comprar.xhtml?faces-redirect=true&codigo=" + partido.getCodigo();
    }
    
    // Getters y Setters
    public List<PartidoFutbol> getPartidos() {
        if (partidos == null) {
            partidos = new ArrayList<>();
        }
        return partidos;
    }
    
    public void setPartidos(List<PartidoFutbol> partidos) {
        this.partidos = partidos;
    }
    
    public PartidoFutbol getPartidoSeleccionado() {
        return partidoSeleccionado;
    }
    
    public void setPartidoSeleccionado(PartidoFutbol partidoSeleccionado) {
        this.partidoSeleccionado = partidoSeleccionado;
    }
}