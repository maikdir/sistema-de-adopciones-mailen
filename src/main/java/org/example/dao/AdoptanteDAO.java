package org.example.dao;

import org.example.modelo.Adoptante;

import java.util.List;

public interface AdoptanteDAO {
    void guardarAdoptante(Adoptante adoptante);
    Adoptante buscarAdoptantePorNombre(String nombre);
    List<Adoptante> listarAdoptantes();
}
