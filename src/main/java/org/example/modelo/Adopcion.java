package org.example.modelo;

import org.example.excepciones.DatosObligatoriosEx;
import org.example.excepciones.MascotaNoEncontradaEx;
import org.example.excepciones.RequisitosCumplidosEx;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Adopcion implements AdopcionI {
    private final Adoptante adoptante;
    private final Mascota mascota;
    private final Empleado empleado;
    private final LocalDateTime fechaHora;
    private final List<String> pasosAdopcion;

    public Adopcion(Adoptante adoptante, Mascota mascota, Empleado empleado) {
        this.adoptante = adoptante;
        this.mascota = mascota;
        this.empleado = empleado;
        this.fechaHora = LocalDateTime.now();
        this.pasosAdopcion = new ArrayList<>();
    }

    @Override
    public Adoptante getAdoptante() {
        return adoptante;
    }

    @Override
    public Mascota getMascota() {
        return mascota;
    }

    @Override
    public Empleado getEmpleado() {
        return empleado;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public List<String> getPasosAdopcion() {
        List<String> pasos = new ArrayList<>();
        pasos.add("Datos del responsable de la adopción:");
        pasos.add("- Nombre: " + adoptante.getNombre());
        pasos.add("- Edad: " + adoptante.getEdad());
        pasos.add("- Dirección: " + adoptante.getDireccion());

        pasos.add("Mascota adoptada: " + mascota.getNombreMascota());

        if (mascota.getCuidadosEspecie() != null && !mascota.getCuidadosEspecie().isBlank()) {
            pasos.add("Recomendaciones personales: " + mascota.getCuidadosEspecie());
        }

        switch (mascota.getEspecie()) {
            case PERRO:
                pasos.add("Recomendación veterinaria: Proporcionar la vacuna antirrábica y desparasitar.");
                break;
            case GATO:
                pasos.add("Recomendación veterinaria: Control de pulgas y revisión dental.");
                break;
            case CONEJO:
                pasos.add("Recomendación veterinaria: Mantener jaula limpia y alimentación rica en fibra.");
                break;
            default:
                pasos.add("Recomendación veterinaria: Cuidado estándar para mascotas.");
                break;
        }

        return pasos;
    }

    public void registrar() throws DatosObligatoriosEx, MascotaNoEncontradaEx, RequisitosCumplidosEx{
        verificarDatos();
        Veterinaria.registrarAdopcion(this);
    }

    @Override
    public void verificarDatos() throws DatosObligatoriosEx, MascotaNoEncontradaEx, RequisitosCumplidosEx {
        if (adoptante == null || mascota == null || empleado == null) {
            throw new DatosObligatoriosEx("Faltan datos obligatorios para verificar la adopción.");
        }

        if (mascota.getNombreMascota() == null || mascota.getNombreMascota().isBlank()) {
            throw new MascotaNoEncontradaEx("La mascota no tiene un nombre válido.");
        }

        if (!mascota.estaDisponibleParaAdopcion()) {
            throw new RequisitosCumplidosEx("La mascota no está disponible para adopción.");
        }
    }

    @Override
    public void verificarDisponibilidad() throws MascotaNoEncontradaEx {
        if (!mascota.estaDisponibleParaAdopcion()) {
            throw new MascotaNoEncontradaEx(mascota);
        }
        pasosAdopcion.add("Mascota disponible para adopción: " + mascota.getNombreMascota());
        mascota.setDisponible(false);
    }

    @Override
    public abstract void verificarRequisitosEspecificos() throws RequisitosCumplidosEx;

    @Override
    public abstract void ofrecerRecomendacionesAdicionales();

    public void procesarAdopcion() throws DatosObligatoriosEx, MascotaNoEncontradaEx, RequisitosCumplidosEx {
        System.out.println("Creando adopción...");
        verificarDatos();
        System.out.println("Procesando adopción...");
        System.out.println("Adopción procesada exitosamente.");
    }
}
