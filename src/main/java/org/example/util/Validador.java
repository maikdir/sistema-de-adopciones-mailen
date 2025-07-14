package org.example.util;

import org.example.excepciones.ExcepcionEdadPersona;
import org.example.excepciones.ExcepcionMascota;
import org.example.excepciones.ExcepcionNombrePersona;
import org.example.excepciones.ExcepcionPersona;
import org.example.modelo.Adoptante;
import org.example.modelo.MascotaI;
import org.example.modelo.Veterinaria;

public class Validador {

    private static Veterinaria veterinaria;

    public static void setVeterinaria(Veterinaria vet) {
        veterinaria = vet;
    }

    public static boolean validadprMascota(MascotaI unaMascota) {
        try {
            MascotaI encontrada = veterinaria.buscarMascota(unaMascota);
            if (encontrada == null) {
                throw new ExcepcionMascota();
            }
            return true;
        } catch (ExcepcionMascota e) {
            System.out.println(e.getMessage());
            return false;
        }
    }
    public static boolean NoVacio(String texto) {
        return (texto != null && !texto.trim().isEmpty());
    }

    public static boolean esPositivo(String texto) {
        try {
            int valor = Integer.parseInt(texto);
            return valor > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean sonTextosIguales(String texto1, String texto2) {
        return texto1.equals(texto2);
    }
}
