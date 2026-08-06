package org.example.controlador;

import org.example.dao.EmpleadoDAO;
import org.example.dao.EmpleadoDaoImpl;
import org.example.modelo.Empleado;
import org.example.vista.InicioSesionVista;
import org.example.vista.RegistroVista;

import javax.swing.*;

import static org.example.util.Validador.NoVacio;

public class RegistroController {
    private RegistroVista vistaRegistro;
    private EmpleadoDAO empleadoDAO;

    public RegistroController(RegistroVista vista) {
        this.vistaRegistro = vista;
        this.empleadoDAO = new EmpleadoDaoImpl();
        vistaRegistro.setVisible(true);

        vistaRegistro.getBotonRegistrar().addActionListener(e -> {
            String nombre = vistaRegistro.getNombre().trim();
            String usuario = vistaRegistro.getUsuario().trim();
            String contrasena = vistaRegistro.getContrasena().trim();

            if (!NoVacio(nombre) || !NoVacio(usuario) || !NoVacio(contrasena)) {
                vistaRegistro.mostrarMensaje("Todos los campos son obligatorios.");
                return;
            }

            Empleado nuevoEmpleado = new Empleado( nombre, usuario, contrasena);
            empleadoDAO.guardar(nuevoEmpleado);

            JOptionPane.showMessageDialog(vistaRegistro, "Empleado registrado con éxito.");

            vistaRegistro.dispose();
            new InicioSesionController(new InicioSesionVista());
        });

        vistaRegistro.getBotonVolver().addActionListener(e -> {
            vistaRegistro.dispose();
            new InicioSesionController(new InicioSesionVista());
        });
    }
}
