package org.example.factory;

import org.example.modelo.*;

public class AdopcionConejoFactory implements  AdopcionFactory{
    @Override
    public Adopcion crearAdopcion(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        return new AdopcionConejo(adoptante, mascota, empleado);
    }
}
