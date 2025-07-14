package org.example.util;

import org.example.modelo.Adopcion;
import org.example.modelo.Adoptante;
import org.example.modelo.Mascota;

import java.time.LocalDateTime;
import java.util.*;

public class Operaciones {

    public static List<Mascota> obtenerMascotasConCuidadosEspeciales(List<Adopcion> adopciones){
        List<Mascota> mascotasConCuidadosEspeciales = new ArrayList<>();
        for(Adopcion adopcion : adopciones){
            Mascota mascota = adopcion.getMascota();
            if(mascota.getEstado().requuiereCuidadosEspeciales()){
                mascotasConCuidadosEspeciales.add(mascota);
            }
        }return mascotasConCuidadosEspeciales;
    }

    public static List<String> nombresAdoptantes(List<Adopcion> adopciones){
        List<String> nombresAdoptantes = new ArrayList<>();
        for(Adopcion adopcion : adopciones){
            String nombre = adopcion.getAdoptante().getNombre();
            if(!nombresAdoptantes.contains(nombre)){
                nombresAdoptantes.add(nombre);
            }
        }
        return nombresAdoptantes;
    }

    public List <Mascota> listaMascotasOrdenadasPorNombre(List<Adopcion> adopciones) {
        List<Mascota> mascotasOrdenadas = new ArrayList<>();
        for (Adopcion adopcion : adopciones) {
            Mascota mascota = adopcion.getMascota();
            if (mascota != null) {
                mascotasOrdenadas.add(mascota);
            }
        }
        Collections.sort(mascotasOrdenadas);
        return mascotasOrdenadas;
    }

    public static List <Mascota> buscarMascotasPorPesoMinimo(List<Adopcion> adopciones, double pesoMinimo){
        List <Mascota> mascotasSegunSuPeso = new ArrayList<>();
        for(Adopcion adopcion : adopciones){
            Mascota mascota = adopcion.getMascota();
            if(mascota.getPeso()> pesoMinimo){
                mascotasSegunSuPeso.add(mascota);
            }
        }
        return mascotasSegunSuPeso;
    }

    public static String ConcatenarNombresMascotas (List<Adopcion> adopciones) {
        String nombresMascotas = "";
        for (Adopcion adopcion : adopciones) {
            Mascota mascota = adopcion.getMascota();
            if (mascota != null) {
                if (!nombresMascotas.isEmpty()) {
                    nombresMascotas += ", ";
                }
                nombresMascotas += mascota.getNombreMascota();
            }
        }
        return nombresMascotas;
    }

    public static double PromedioEdadesAdoptantes(List<Adopcion> adopciones){
        int sumaEdades = 0;
        int cantidadEdades = 0;
        for (Adopcion adopcion : adopciones) {
            Adoptante adoptante = adopcion.getAdoptante();
            if (adoptante != null) {
                sumaEdades += adoptante.getEdad();
                cantidadEdades++;
            }
        }
        return (double) sumaEdades /cantidadEdades;
    }

    public static List<Adopcion> adopcionesRecientes (List <Adopcion> adopciones){
        List<Adopcion> adopcionesRecientes = new ArrayList<>();
        LocalDateTime fecha = LocalDateTime.now().minusDays(30);

        for (Adopcion adopcion : adopciones) {
            if(adopcion.getFechaHora().isAfter(fecha)){
                adopcionesRecientes.add(adopcion);
            }
        }
        return adopcionesRecientes;
    }



}
