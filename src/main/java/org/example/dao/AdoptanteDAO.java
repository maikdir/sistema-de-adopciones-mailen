package org.example.dao;

import org.example.modelo.Adoptante;

import java.util.List;

public interface AdoptanteDAO {
    void guardarAdoptante(Adoptante adoptante);
    Adoptante buscarAdoptantePorDni(String dni);
    void actualizarAdoptante(Adoptante adoptante);
    Adoptante buscarAdoptantePorId(int id);
}
