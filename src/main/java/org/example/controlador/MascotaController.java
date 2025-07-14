package org.example.controlador;

import org.example.dao.MascotaDAO;
import org.example.dao.MascotaDaoImpl;
import org.example.modelo.Especie;
import org.example.modelo.Mascota;

public class MascotaController {
    private final MascotaDAO mascotaDAO;

    public MascotaController() {
        this.mascotaDAO = new MascotaDaoImpl();
    }

    public void registrarMascota(String nombre, String fechaNacimiento, double peso, Especie especie) {
        Mascota mascota = new Mascota(nombre, fechaNacimiento, peso, especie);
        mascotaDAO.guardar(mascota);
    }

    public Mascota buscarPorNombre(String nombre) {
        return mascotaDAO.buscarMascota(nombre);
    }

}
