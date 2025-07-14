package org.example.modelo;

import org.example.excepciones.RequisitosCumplidosEx;

public class AdopcionPerro extends Adopcion {

    public AdopcionPerro(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        super(adoptante, mascota, empleado);
    }

    @Override
    public void verificarRequisitosEspecificos() throws RequisitosCumplidosEx {
        boolean antirrabica = true;
        if (!antirrabica) {
            throw new RequisitosCumplidosEx("El perro no cuenta con la antirrabica. ");
        }
        getPasosAdopcion().add("Verificación superada.");
        boolean desparacitacion = true;
        if (!desparacitacion) {
            throw new RequisitosCumplidosEx("El perro no ha sido desparacitado. ");
        }
        getPasosAdopcion().add("Verificación superada.");
    }

    @Override
    public void ofrecerRecomendacionesAdicionales() {
        getPasosAdopcion().add("Recomendación: Proporcionar la vacuna antirrabica y desparacitar");
    }
}
