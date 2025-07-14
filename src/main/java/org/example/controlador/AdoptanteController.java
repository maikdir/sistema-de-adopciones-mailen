package org.example.controlador;

import org.example.dao.AdoptanteDAO;
import org.example.dao.AdoptanteDAOImpl;
import org.example.modelo.Adoptante;

public class AdoptanteController {
    private final AdoptanteDAO adoptanteDAO;

    public AdoptanteController() {
        this.adoptanteDAO= new AdoptanteDAOImpl();
    }

    public void registrarAdoptante(String nombre, int edad, String direccion) {
        Adoptante adoptante = new Adoptante(nombre, edad, direccion);
        adoptanteDAO.guardarAdoptante(adoptante);
    }

    public Adoptante buscarAdoptantePorNombre(String nombre) {
        return adoptanteDAO.buscarAdoptantePorNombre(nombre);
    }
}
