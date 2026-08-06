package org.example.controlador;

import org.example.dao.AdopcionDAO;
import org.example.dao.AdopcionDaoImpl;
import org.example.modelo.Adopcion;
import org.example.modelo.Ticket;
import org.example.vista.TicketVista;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TicketController {
    private TicketVista vista;
    private Adopcion adopcion;

    public TicketController(int adopcionId) {
        AdopcionDAO adopcionDAO = new AdopcionDaoImpl();

        Adopcion adopcion = adopcionDAO.buscarAdopcionPorId(adopcionId);

        if (adopcion == null) {
            JOptionPane.showMessageDialog(null, "No se encontró la adopción.");
            return;
        }

        Ticket ticket = new Ticket(adopcion);
        TicketVista vista = new TicketVista();
        vista.getAreaTicket().setText(ticket.generarTexto());
        vista.setVisible(true);
    }

    public TicketController(Adopcion adopcion) {
        this.adopcion = adopcion;
        this.vista = new TicketVista();

        Ticket ticket = new Ticket(adopcion);
        String textoTicket = ticket.generarTexto(); // Este método lo crearemos abajo

        vista.getAreaTicket().setText(textoTicket);
        vista.setVisible(true);
        vista.toFront();

        vista.getBotonEnviar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO: reemplazar con lógica real de envío por correo
                JOptionPane.showMessageDialog(vista, "Ticket enviado por correo (simulado).", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            }
        });
    }
}
