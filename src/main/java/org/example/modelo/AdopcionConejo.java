package org.example.modelo;

import org.example.excepciones.RequisitosCumplidosEx;

public class AdopcionConejo extends Adopcion {

    public AdopcionConejo(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        super(adoptante, mascota, empleado);
    }

    @Override
    public void verificarRequisitosEspecificos() throws RequisitosCumplidosEx {
        boolean jaulaAcorde = false;
        if (jaulaAcorde) {
            throw new RequisitosCumplidosEx("El conejo debe contar con una jaula grande.");
        }
        getPasosAdopcion().add("Verificación superada.");
    }

    @Override
    public void ofrecerRecomendacionesAdicionales() {
        getPasosAdopcion().add("Recomendación: Limpiar la jaula regularmente y ofrecer verduras frescas.");
    }
}
