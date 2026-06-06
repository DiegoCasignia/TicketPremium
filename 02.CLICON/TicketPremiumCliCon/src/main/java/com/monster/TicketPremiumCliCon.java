package com.monster;

import com.monster.vista.ConsolaView;

/**
 *
 * @author diego
 */
public class TicketPremiumCliCon {

    public static void main(String[] args) {
        System.out.println("Iniciando TicketPremium - Cliente Consola...");

        try {
            ConsolaView vista = new ConsolaView();
            vista.iniciar();
        } catch (Exception e) {
            System.err.println("Error al iniciar la aplicación: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
