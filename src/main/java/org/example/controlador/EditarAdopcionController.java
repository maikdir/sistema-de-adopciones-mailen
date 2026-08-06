package org.example.controlador;

import org.example.dao.*;
import org.example.modelo.AdopcionData;
import org.example.modelo.Adoptante;
import org.example.modelo.Mascota;
import org.example.vista.EditarAdopcionVista;

import javax.swing.*;
import java.util.List;

public class EditarAdopcionController {

    private final EditarAdopcionVista vista;
    private final AdopcionData adopcion;

    private final AdoptanteDAO adoptanteDAO;
    private final MascotaDAO mascotaDAO;
    private final AdopcionDAO adopcionDAO;

    public EditarAdopcionController(AdopcionData adopcion) {
        this.adopcion = adopcion;

        vista = new EditarAdopcionVista();

        adoptanteDAO = new AdoptanteDAOImpl();
        mascotaDAO = new MascotaDaoImpl();
        adopcionDAO = new AdopcionDaoImpl();

        vista.setDireccionActual(adopcion.getDireccionAdoptante());

        List<Mascota> mascotas = mascotaDAO.listarMascotasDisponiblesMasActual(adopcion.getMascotaId());
        vista.cargarMascotas(mascotas);

        vista.setVisible(true);
        vista.getBtnGuardar().addActionListener(e -> guardarCambios());
        vista.getBtnCancelar().addActionListener(e -> vista.dispose());

    }

    private void guardarCambios() {
        String nuevaDireccion = vista.getDireccion();
        Mascota nuevaMascota = vista.getMascotaSeleccionada();

        if (nuevaDireccion.isEmpty()) {
            JOptionPane.showMessageDialog(vista, "La dirección no puede estar vacía.");
            return;
        }

        if (nuevaMascota == null) {
            JOptionPane.showMessageDialog(vista, "Debe seleccionar una mascota.");
            return;
        }

        try {
            // 1. Actualizar dirección del adoptante
            Adoptante adoptante = adoptanteDAO.buscarAdoptantePorId(adopcion.getAdoptanteId());
            adoptante.setDireccion(nuevaDireccion);
            adoptanteDAO.actualizarAdoptante(adoptante);

            // 2. Liberar mascota anterior
            Mascota mascotaAnterior = mascotaDAO.buscarMascotaPorId(adopcion.getMascotaId());
            mascotaAnterior.setDisponible(true);
            mascotaDAO.actualizar(mascotaAnterior);

            // 3. Marcar nueva mascota como no disponible
            nuevaMascota.setDisponible(false);
            mascotaDAO.actualizar(nuevaMascota);

            // 4. Actualizar adopción con nueva mascota
            adopcionDAO.actualizarMascotaAdopcion(adopcion.getId(), nuevaMascota.getId());

            JOptionPane.showMessageDialog(vista, "Adopción actualizada correctamente.");
            vista.dispose();

            new HistorialAdopcionController();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(vista, "Error al actualizar adopción: " + e.getMessage());
        }
    }
}
