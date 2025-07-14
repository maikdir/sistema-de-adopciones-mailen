package org.example.modelo;

import org.example.contenedor.ContenidoI;

public class Elemento implements ContenidoI {

    private String detalle;

    public Elemento(String detalle) {
        this.detalle = detalle;
    }

    public String getDetalle() {
        return detalle;
    }
    @Override
    public boolean esMascota() {
        return false;
    }

    @Override
    public boolean esElemento() {
        return true;
    }
}
