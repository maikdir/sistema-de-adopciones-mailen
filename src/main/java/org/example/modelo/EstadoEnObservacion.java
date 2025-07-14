package org.example.modelo;

import org.example.util.EmailSender;

import java.util.ArrayList;
import java.util.List;

public class EstadoEnObservacion implements EstadoI {
    private EmailSender emailSender;

    public EstadoEnObservacion() {
        this.emailSender = new EmailSender(); // Usa la implementación simulada
    }
    @Override
    public boolean quiereJugar() {
        return false; //Ya que nunca quiere jugar
    }
    @Override
    public List<String> recomendaciones(String cuidadosBase) {
        List<String> cuidados = new ArrayList<>();
        cuidados.add(cuidadosBase);
        cuidados.add("Medicación esencial");
        cuidados.add("Monitoreo constante");
        cuidados.add("Buen descanso");
        cuidados.add("Ejercicio suave, solo si el veterinario lo aprueba");
        return cuidados;
    }

    @Override
    public void registrarTemperatura(Mascota mascota, double temperaturaNueva) {
        emailSender.enviarEmail("urgencia@pfelices.com", "vetacargo@pfelices.com", "Mascota en observación", "La mascota "+ mascota.getNombreMascota()+ " ha registrado un cmabio de temperatura a "+ temperaturaNueva+ "°C");
        if (temperaturaNueva <39.0){
            mascota.cambiarEstado(new EstadoRequiereCuidados());
        }
    }

    @Override
    public String getDescripcion() {
        return "En observación: requiere monitoreo del veterinario a cargo";
    }

    @Override
    public boolean requuiereCuidadosEspeciales() {
        return true;
    }
}
