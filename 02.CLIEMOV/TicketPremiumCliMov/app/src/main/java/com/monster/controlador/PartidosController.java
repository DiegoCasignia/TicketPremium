package com.monster.controlador;

import com.monster.modelo.PartidoFutbol;
import com.monster.servicio.TicketPremiumServiceClient;
import java.util.ArrayList;
import java.util.List;

public class PartidosController {
    
    private final TicketPremiumServiceClient serviceClient;
    private List<PartidoFutbol> partidos;
    private PartidoFutbol partidoSeleccionado;
    private boolean cargando = false;
    
    public PartidosController() {
        this.serviceClient = new TicketPremiumServiceClient();
        this.partidos = new ArrayList<>();
    }
    
    public List<PartidoFutbol> cargarPartidos() {
        cargando = true;
        try {
            partidos = serviceClient.consultarPartidosDisponibles();
            if (partidos == null) {
                partidos = new ArrayList<>();
            }
        } catch (Exception e) {
            partidos = new ArrayList<>();
            throw new RuntimeException("Error al cargar partidos: " + e.getMessage());
        } finally {
            cargando = false;
        }
        return partidos;
    }
    
    public PartidoFutbol seleccionarPartido(int posicion) {
        if (partidos != null && posicion >= 0 && posicion < partidos.size()) {
            partidoSeleccionado = partidos.get(posicion);
        }
        return partidoSeleccionado;
    }
    
    public List<PartidoFutbol> getPartidos() {
        return partidos;
    }
    
    public PartidoFutbol getPartidoSeleccionado() {
        return partidoSeleccionado;
    }
    
    public boolean isCargando() {
        return cargando;
    }
}