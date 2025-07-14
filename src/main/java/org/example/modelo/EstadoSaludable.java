package org.example.modelo;

import java.util.ArrayList;
import java.util.List;

public class EstadoSaludable implements EstadoI {
    @Override
    public boolean quiereJugar() {
        return true; // Ya que siempre quiere jugar
    }

    @Override
    public List<String> recomendaciones(String cuidadosBase) {
        List<String> recomendaciones = new ArrayList<String>();
        recomendaciones.add(cuidadosBase);
        recomendaciones.add("Ejercicio diario");
        recomendaciones.add("Alimentación balanceada");
        recomendaciones.add("Controles de rutina");
        return recomendaciones;

    }

    @Override
    public void registrarTemperatura(Mascota mascota, double temperaturaNueva) {
        if (temperaturaNueva >= 38.0){
            mascota.cambiarEstado(new EstadoRequiereCuidados());
        }
    }

    @Override
    public String getDescripcion() {
        return "Saludable: la mascota esta en buen estado";
    }

    @Override
    public boolean requuiereCuidadosEspeciales() {
        return false;
    }
}
