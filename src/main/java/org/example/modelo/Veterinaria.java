package org.example.modelo;

import java.util.ArrayList;
import java.util.List;

public class Veterinaria {

    private static List<Adopcion> adopciones = new ArrayList<>();
    private static List<MascotaI> mascotas = new ArrayList<>();

    public static void registrarAdopcion(Adopcion adopcion) {
        adopciones.add(adopcion);
    }

    public static List<Adopcion> getAdopciones() {
        return adopciones;
    }

    public static void mostrarAdopciones() {
        for (Adopcion adopcion : adopciones) {
            System.out.println("- " + adopcion.getFechaHora() + " - "
                    + adopcion.getMascota().getNombreMascota() + " adoptado por "
                    + adopcion.getAdoptante().getNombre() + " gestionado por "
                    + adopcion.getEmpleado().getNombre());
        }
    }

    public static void agregarMascota(MascotaI mascota) {
        mascotas.add(mascota);
    }

    public static MascotaI buscarMascota(MascotaI buscada) {
        for (MascotaI m : mascotas) {
            if (m.getNombreMascota().equalsIgnoreCase(buscada.getNombreMascota())) {
                return m;
            }
        }
        return null;
    }

    public static List<MascotaI> getMascotas() {
        return mascotas;
    }
}
