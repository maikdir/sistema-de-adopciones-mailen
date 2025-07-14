package org.example.factory;

import org.example.modelo.*;

public class AdopcionGatoFactory implements AdopcionFactory {

    @Override
    public Adopcion crearAdopcion(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        return new AdopcionGato(adoptante, mascota, empleado);
    }
}
