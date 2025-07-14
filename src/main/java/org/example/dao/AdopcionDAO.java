package org.example.dao;

import org.example.modelo.Adopcion;

import java.util.List;

public interface AdopcionDAO {
    void guardarAdopcion(Adopcion adopcion);
    List<Adopcion> obtenerAdopciones();

}
