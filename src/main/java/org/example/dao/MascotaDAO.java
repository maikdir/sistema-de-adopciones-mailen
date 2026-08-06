package org.example.dao;

import org.example.modelo.Mascota;

import java.util.List;

public interface MascotaDAO {
    void guardar(Mascota mascota);
    Mascota buscarMascota(String nombre);
    List<Mascota> listarMascotasDisponibles();
    void eliminarMascota(String nombre);
    Mascota buscarMascotaPorId(int id);
    void actualizar(Mascota mascotaSeleccionada);
    List<Mascota> listarMascotasDisponiblesMasActual(int mascotaActualId);
}
