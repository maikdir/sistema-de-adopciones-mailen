package org.example.dao;

import org.example.modelo.Adopcion;

import java.util.List;

public interface AdopcionDAO {
    void guardarAdopcion(Adopcion adopcion);
    void eliminarAdopcion(int id);
    void actualizarMascotaAdopcion(int adopcionId, int nuevaMascotaId);
    Adopcion buscarAdopcionPorId(int id);

}
