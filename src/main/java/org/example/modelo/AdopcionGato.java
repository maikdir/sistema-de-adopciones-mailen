package org.example.modelo;

import org.example.excepciones.RequisitosCumplidosEx;

public class AdopcionGato extends Adopcion {

    public AdopcionGato(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        super(adoptante, mascota, empleado);
    }

    @Override
    public void verificarRequisitosEspecificos() throws RequisitosCumplidosEx {
        boolean vacunas = true;
        if (!vacunas) {
            throw new RequisitosCumplidosEx("El gato no ha recibido vacunas");
        }
        getPasosAdopcion().add("Verificación superada.");
    }

    @Override
    public void ofrecerRecomendacionesAdicionales() {
        getPasosAdopcion().add(" Recomendación: Proporcionar vacunas y realizar controles médicos.");
    }
}
