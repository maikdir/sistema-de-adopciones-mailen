package org.example.dao;

import org.example.modelo.Mascota;

import java.util.List;

public interface MascotaDAO {
    void guardar(Mascota mascota);
    Mascota buscarMascota(String nombre);
    List<Mascota> listarMascotas();
    void eliminarMascota(String nombre);
}
