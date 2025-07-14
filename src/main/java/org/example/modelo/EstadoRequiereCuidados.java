package org.example.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EstadoRequiereCuidados implements EstadoI {
    private Random random = new Random();

    @Override
    public boolean quiereJugar() {
        return random.nextBoolean(); // alternaa entre true y false
    }

    @Override
    public List<String> recomendaciones(String cuidadosBase) {
        List<String> cuidados = new ArrayList<>();
        cuidados.add(cuidadosBase);
        cuidados.add("Controlar su hidratación");
        cuidados.add("Dar medicación");
        return cuidados;
    }

    @Override
    public void registrarTemperatura(Mascota mascota, double temperaturaNueva) {
        if( temperaturaNueva >= 39.0){
            mascota.cambiarEstado(new EstadoEnObservacion());
        }else if (temperaturaNueva <38.0){
            mascota.cambiarEstado(new EstadoSaludable());
        }
    }

    @Override
    public String getDescripcion() {
        return "Requiere cuidados especiales: necesita atención adicional";
    }

    @Override
    public boolean requuiereCuidadosEspeciales() {
        return true;
    }

}
