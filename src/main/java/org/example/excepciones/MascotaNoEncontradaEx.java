package org.example.excepciones;

import org.example.modelo.Mascota;

public class MascotaNoEncontradaEx extends Exception {
    public MascotaNoEncontradaEx(Mascota mascota) {
        super("La mascota" + mascota.getNombreMascota()+ " no ha sido encontrada");
    }
    public MascotaNoEncontradaEx(String mensaje) {
    super(mensaje);
}
}
