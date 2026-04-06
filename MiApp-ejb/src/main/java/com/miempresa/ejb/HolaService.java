package com.miempresa.ejb;

import jakarta.ejb.Stateless;

/**
 * EJB de ejemplo - Servicio sin estado
 */
@Stateless
public class HolaService {

    public String saludar(String nombre) {
        return "Hola, " + nombre + "! Desde el modulo EJB.";
    }
}