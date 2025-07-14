package org.example.factory;

import org.example.modelo.Adopcion;
import org.example.modelo.Adoptante;
import org.example.modelo.Empleado;
import org.example.modelo.Mascota;

public interface AdopcionFactory {
    Adopcion crearAdopcion(Adoptante adoptante, Mascota mascota, Empleado empleado);
}
