package org.example.modelo;

import java.time.format.DateTimeFormatter;

public class Ticket {
    private Adopcion adopcion;

    public Ticket(Adopcion adopcion) {
        this.adopcion = adopcion;
    }

    public String generarTexto() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        StringBuilder sb = new StringBuilder();

        sb.append("---------------------------------------\n");
        sb.append("           TICKET DE ADOPCIÓN          \n");
        sb.append("---------------------------------------\n\n");

        sb.append("Fecha y Hora: ").append(adopcion.getFechaHora().format(formatter)).append("\n\n");

        sb.append("Datos del Adoptante:\n");
        sb.append("Nombre: ").append(adopcion.getAdoptante().getNombre()).append("\n");
        sb.append("Edad: ").append(adopcion.getAdoptante().getEdad()).append("\n");
        sb.append("Dirección: ").append(adopcion.getAdoptante().getDireccion()).append("\n\n");

        sb.append("Datos de la Mascota:\n");
        sb.append("Nombre: ").append(adopcion.getMascota().getNombreMascota()).append("\n");
        sb.append("Fecha de Nacimiento: ").append(adopcion.getMascota().getFechaDeNacimiento()).append("\n");
        sb.append("Peso: ").append(adopcion.getMascota().getPeso()).append("\n");
        sb.append("Especie: ").append(adopcion.getMascota().getEspecie()).append("\n");
        sb.append("Recomendaciones: ").append(adopcion.getMascota().getCuidadosEspecie()).append("\n\n");

        sb.append("Empleado encargado: ").append(adopcion.getEmpleado().getNombre()).append("\n\n");

        sb.append("Pasos de la adopción:\n");
        for (String paso : adopcion.getPasosAdopcion()) {
            sb.append("- ").append(paso).append("\n");
        }

        sb.append("\n---------------------------------------\n");
        sb.append("        GRACIAS POR SU ADOPCIÓN        \n");
        sb.append("---------------------------------------\n");

        return sb.toString();
    }

}
