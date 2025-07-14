package org.example.controlador;

import org.example.dao.EmpleadoDAO;
import org.example.dao.EmpleadoDaoImpl;
import org.example.modelo.Empleado;
import org.example.modelo.EmpleadoLogueado;
import org.example.vista.InicioSesionVista;
import org.example.vista.RegistroVista;

import static org.example.util.Validador.NoVacio;

public class InicioSesionController {
    private InicioSesionVista loginView;
    private EmpleadoDAO empleadoDAO = new EmpleadoDaoImpl();

    public InicioSesionController(InicioSesionVista vista) {
        this.loginView = vista;
        loginView.setVisible(true);

        loginView.getBotonIngresar().addActionListener(e -> {
            String usuario = vista.getUsuario().trim();
            String contrasena = vista.getContrasena().trim();

            if (!NoVacio(usuario) || !NoVacio(contrasena)) {
                vista.mostrarMensaje("Uno o más de los campos se encuentra en blanco");
                return;
            }

            Empleado empleadoEncontrado = empleadoDAO.buscarPorCredenciales(usuario, contrasena);

            if (empleadoEncontrado != null) {
                EmpleadoLogueado.getInstance().setEmpleado(empleadoEncontrado);
                loginView.dispose();
                new MenuController(empleadoEncontrado.getNombre());
            } else {
                loginView.mostrarMensaje("Usuario o contraseña incorrectos.");
            }

        });

        // Botón Registrarse → abrir RegistroEmpleadoView
        loginView.getBotonRegistrarse().addActionListener(e -> {
            loginView.dispose();
            new RegistroController(new RegistroVista());
        });
    }
}
