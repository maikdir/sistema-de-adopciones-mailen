package org.example.controlador;

import org.example.dao.*;
import org.example.excepciones.DatosObligatoriosEx;
import org.example.excepciones.MascotaNoEncontradaEx;
import org.example.excepciones.RequisitosCumplidosEx;
import org.example.modelo.*;
import org.example.vista.AdopcionVista;

import javax.swing.*;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeParseException;
import java.util.List;

public class AdopcionController {

    private final AdopcionVista vista;
    private final MascotaDAO mascotaDAO;
    private final AdoptanteDAO adoptanteDAO;
    private final AdopcionDAO adopcionDAO;

    public AdopcionController(AdopcionVista vista) {
        this.vista = vista;
        this.mascotaDAO = new MascotaDaoImpl();
        this.adopcionDAO = new AdopcionDaoImpl();
        this.adoptanteDAO =new AdoptanteDAOImpl();

        List<Mascota> mascotas = mascotaDAO.listarMascotasDisponibles();
        vista.cargarMascotas(mascotas);


        vista.setVisible(true);

        vista.getBotonUsarExistente().addActionListener(e -> {
            vista.mostrarPanelExistente();
        });

        vista.getBotonNuevoAdoptante().addActionListener(e -> {
            vista.mostrarPanelNuevo();
        });

        vista.getBotonRegistrar().addActionListener(e -> {
            String dni = vista.getCampoDNI().getText().trim();
            String nombreAdoptante = vista.getCampoNombre().getText().trim();
            String fechaTexto = vista.getCampoFechaNacimiento().getText().trim();
            String direccion = vista.getCampoDireccion().getText().trim();
            Mascota mascotaSeleccionada = vista.getMascotaSeleccionada();

            if (dni.isEmpty() || nombreAdoptante.isEmpty() || fechaTexto.isEmpty() || direccion.isEmpty() || mascotaSeleccionada == null) {
                mostrarError("Todos los campos son obligatorios.");
                return;
            }


            Empleado empleado = EmpleadoLogueado.getInstance().getEmpleado();
            if (empleado == null) {
                mostrarError("No hay un empleado logueado.");
                return;
            }


            LocalDate fechaNacimiento;

            try{
                fechaNacimiento = LocalDate.parse(fechaTexto);
            }catch (DateTimeParseException ex){
                mostrarError("La fecha de nacimiento es invalida.");
                return;
            }
            int edad = Period.between(fechaNacimiento, LocalDate.now()).getYears();

            if (edad < 18) {
                mostrarError("El adoptante debe ser mayor de edad.");
                return;
            }
            try {
                Adoptante adoptanteExistente = adoptanteDAO.buscarAdoptantePorDni(dni);

                Adoptante adoptante;

                if (adoptanteExistente != null) {
                    adoptante = adoptanteExistente;

                    if (!direccion.equals(adoptanteExistente.getDireccion())) {
                        adoptante.setDireccion(direccion);
                        adoptanteDAO.actualizarAdoptante(adoptante);
                    }

                } else {
                    adoptante = new Adoptante(dni, nombreAdoptante, fechaNacimiento, direccion);
                    adoptante.validarDatos();
                    adoptanteDAO.guardarAdoptante(adoptante);
                }

                System.out.println("Creando adopción...");
                Adopcion adopcion = mascotaSeleccionada.crearAdopcion(adoptante, empleado);

                System.out.println("Procesando adopción...");
                adopcion.procesarAdopcion();

                adopcionDAO.guardarAdopcion(adopcion);
                mascotaSeleccionada.setDisponible(false);
                mascotaDAO.actualizar(mascotaSeleccionada);

                mostrarMensaje("Adopción registrada exitosamente.");
                new TicketController(adopcion);

                vista.dispose();

                new MenuController(empleado.getNombre());

            } catch (DatosObligatoriosEx | MascotaNoEncontradaEx | RequisitosCumplidosEx ex) {
                ex.printStackTrace();  // Para ver el error en consola
                mostrarError("Error al registrar adopción: " + ex.getMessage());
            }
        });

        vista.getBotonBuscarPorDni().addActionListener(e -> {
            String dni = vista.getCampoDNI().getText().trim();

            if (dni.isEmpty()) {
                mostrarError("Ingrese un DNI.");
                return;
            }

            Adoptante adoptante = adoptanteDAO.buscarAdoptantePorDni(dni);

            if (adoptante != null) {
                vista.completarDatosAdoptante(adoptante);
                vista.mostrarDatosAdoptanteExistente();
                mostrarMensaje("Adoptante encontrado.");
            } else {
                mostrarError("No existe un adoptante con ese DNI. Use la opción Crear nuevo adoptante.");
            }
        });

        vista.getBotonEditarDireccion().addActionListener(e -> {
            vista.habilitarSoloDireccion();
        });

        vista.getBotonCancelar().addActionListener(e -> {

            vista.dispose();

            Empleado empleado = EmpleadoLogueado.getInstance().getEmpleado();

            new MenuController(empleado.getNombre());

        });



    }



    private void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(vista, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
