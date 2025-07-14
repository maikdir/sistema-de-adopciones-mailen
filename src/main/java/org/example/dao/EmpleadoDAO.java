package org.example.dao;

import org.example.modelo.Empleado;

import java.util.List;

public interface EmpleadoDAO {

    void guardar(Empleado emp);
    Empleado buscarPorUsuario(String usuario);
    List<Empleado> obtenerTodos();
    Empleado buscarPorCredenciales(String usuario, String contrasena);

}
