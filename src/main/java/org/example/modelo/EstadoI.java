package org.example.modelo;

import java.util.List;

public interface EstadoI {
     boolean quiereJugar();
     List<String> recomendaciones(String cuidadosBase);
    void registrarTemperatura(Mascota mascota, double temperaturaNueva);
    String getDescripcion();
    boolean requuiereCuidadosEspeciales();
}
