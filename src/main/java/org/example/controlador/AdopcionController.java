package org.example.controlador;

import org.example.dao.MascotaDAO;
import org.example.dao.MascotaDaoImpl;
import org.example.excepciones.DatosObligatoriosEx;
import org.example.excepciones.MascotaNoEncontradaEx;
import org.example.excepciones.RequisitosCumplidosEx;
import org.example.modelo.*;
import org.example.vista.AdopcionVista;

import javax.swing.*;
import java.util.List;

public class AdopcionController {

    private final AdopcionVista vista;
    private final MascotaDAO mascotaDAO;

    public AdopcionController(AdopcionVista vista) {
        this.vista = vista;
        this.mascotaDAO = new MascotaDaoImpl();

        List<Mascota> mascotas = mascotaDAO.listarMascotas();
        vista.cargarMascotas(mascotas);

        vista.setVisible(true);

        vista.getBotonRegistrar().addActionListener(e -> {
            String nombreAdoptante = vista.getCampoNombre().getText().trim();
            String edadTexto = vista.getCampoEdad().getText().trim();
            String direccion = vista.getCampoDireccion().getText().trim();
            Mascota mascotaSeleccionada = vista.getMascotaSeleccionada();

            if (nombreAdoptante.isEmpty() || edadTexto.isEmpty() || direccion.isEmpty() || mascotaSeleccionada == null) {
                mostrarError("Todos los campos son obligatorios.");
                return;
            }

            int edadAdoptante;
            try {
                edadAdoptante = Integer.parseInt(edadTexto);
            } catch (NumberFormatException ex) {
                mostrarError("La edad debe ser un número válido.");
                return;
            }

            Empleado empleado = EmpleadoLogueado.getInstance().getEmpleado();
            if (empleado == null) {
                mostrarError("No hay un empleado logueado.");
                return;
            }

            try {
                Adoptante adoptante = new Adoptante(nombreAdoptante, edadAdoptante, direccion);
                System.out.println("Creando adopción...");
                Adopcion adopcion = mascotaSeleccionada.crearAdopcion(adoptante, empleado);
                System.out.println("Procesando adopción...");
                adopcion.procesarAdopcion();
                mascotaDAO.eliminarMascota(mascotaSeleccionada.getNombreMascota());
                mostrarMensaje("Adopción registrada exitosamente.");
                new TicketController(adopcion);

                vista.dispose();

                new MenuController(empleado.getNombre());

            } catch (DatosObligatoriosEx | MascotaNoEncontradaEx | RequisitosCumplidosEx ex) {
                ex.printStackTrace();  // Para ver el error en consola
                mostrarError("Error al registrar adopción: " + ex.getMessage());
            }
        });
    }

    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
