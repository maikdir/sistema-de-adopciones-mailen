package org.example.vista;

import javax.swing.*;

public class TicketVista extends JFrame {
    private JTextArea areaTicket;
    private JButton botonEnviar;

    public TicketVista() {
        setTitle("Ticket de Adopción");
        setSize(500, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        areaTicket = new JTextArea();
        areaTicket.setEditable(false);
        areaTicket.setLineWrap(true);
        areaTicket.setWrapStyleWord(true);
        JScrollPane scroll = new JScrollPane(areaTicket);
        add(scroll);

        botonEnviar = new JButton("Enviar por correo");
        add(botonEnviar);
    }

    public JTextArea getAreaTicket() {
        return areaTicket;
    }

    public JButton getBotonEnviar() {
        return botonEnviar;
    }
}
