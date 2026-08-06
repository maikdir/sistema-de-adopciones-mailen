package org.example.controlador;

import org.example.dao.*;
import org.example.modelo.AdopcionData;
import org.example.modelo.Mascota;
import org.example.vista.HistorialAdopcionVista;

import javax.swing.*;

public class HistorialAdopcionController {


    private HistorialAdopcionVista vista;
    private AdopcionHistorialDAO dao;
    private AdopcionDAO adopcionDAO;
    private MascotaDAO mascotaDAO;

    public HistorialAdopcionController() {

        vista = new HistorialAdopcionVista();
        dao = new AdopcionHistorialDAOImpl();

        adopcionDAO = new AdopcionDaoImpl();
        mascotaDAO = new MascotaDaoImpl();

        vista.cargarAdopciones(dao.obtenerHistorial());

        vista.getBtnCerrar().addActionListener(e -> vista.dispose());

        vista.getBtnEliminar().addActionListener(e -> eliminarAdopcion());
        vista.setVisible(true);

        vista.getBtnEditar().addActionListener(e -> editarAdopcion());

        vista.getBtnTicket().addActionListener(e -> verTicket());

    }

    private void verTicket() {
        AdopcionData seleccionada = vista.getAdopcionSeleccionada();

        if (seleccionada == null) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una adopción.");
            return;
        }

        new TicketController(seleccionada.getId());
    }
    private void editarAdopcion() {
        AdopcionData seleccionada = vista.getAdopcionSeleccionada();

        if (seleccionada == null) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una adopción.");
            return;
        }

        new EditarAdopcionController(seleccionada);

        vista.dispose();
    }

    private void eliminarAdopcion() {
        AdopcionData seleccionada = vista.getAdopcionSeleccionada();

        if (seleccionada == null) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una adopción.");
            return;
        }

        int confirmacion = JOptionPane.showConfirmDialog(
                vista,
                "¿Seguro que querés eliminar esta adopción?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }

        Mascota mascota = mascotaDAO.buscarMascotaPorId(seleccionada.getMascotaId());
        mascota.setDisponible(true);
        mascotaDAO.actualizar(mascota);

        adopcionDAO.eliminarAdopcion(seleccionada.getId());

        vista.cargarAdopciones(dao.obtenerHistorial());

        JOptionPane.showMessageDialog(vista, "Adopción eliminada correctamente.");
    }
}
