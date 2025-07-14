package org.example.controlador;

import org.example.dao.EmpleadoDAO;
import org.example.dao.EmpleadoDaoImpl;
import org.example.modelo.Empleado;
import org.example.modelo.EmpleadoLogueado;

public class EmpleadoController {
    private final EmpleadoDAO empleadoDAO;

    public EmpleadoController() {
        this.empleadoDAO = new EmpleadoDaoImpl();
    }

    public void registrarEmpleado(String nombre, String usuario, String contrasena) {
        Empleado nuevoEmpleado = new Empleado(nombre, usuario, contrasena);
        empleadoDAO.guardar(nuevoEmpleado);
    }
    public boolean loginEmpleado(String usuario, String contrasena) {
        Empleado encontrado =empleadoDAO.buscarPorUsuario(usuario);
        if (encontrado != null && encontrado.getContrasena().equals(contrasena)) {
            EmpleadoLogueado.getInstance().setEmpleado(encontrado);
            return true;
       }
        return false;
    }

    public Empleado getEmpleadoLoqueado(){
        return EmpleadoLogueado.getInstance().getEmpleado();
    }

    public void cerrarSesion(){
        EmpleadoLogueado.getInstance().cerrarSesion();
    }
}
