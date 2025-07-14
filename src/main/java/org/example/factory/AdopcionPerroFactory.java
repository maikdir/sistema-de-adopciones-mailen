package org.example.factory;

import org.example.modelo.*;

public class AdopcionPerroFactory implements AdopcionFactory{

    @Override
    public Adopcion crearAdopcion(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        return new AdopcionPerro(adoptante,mascota , empleado);
    }
}
