package org.example.vista;

import javax.swing.*;
import java.awt.*;

public class MenuVista extends JFrame {
    private JButton botonRegistrarAdopcion;
    private JButton botonCerrarSesion;
    private JLabel etiquetaBienvenida;
    private JButton botonHistorial;

    public MenuVista(String nombreEmpleado) {
        setTitle("Menu Principal");
        setSize(400, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        etiquetaBienvenida = new JLabel("Bienvenido " + nombreEmpleado);
        etiquetaBienvenida.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(etiquetaBienvenida);

        botonRegistrarAdopcion = new JButton("Registrar Adopcion");
        botonRegistrarAdopcion.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createRigidArea(new Dimension(10, 10)));
        add(botonRegistrarAdopcion);

        botonHistorial = new JButton("Historial Adopciones");
        botonHistorial.setAlignmentX(Component.CENTER_ALIGNMENT);

        add(Box.createRigidArea(new Dimension(10,10)));
        add(botonHistorial);

        botonCerrarSesion = new JButton("Cerrar Sesion");
        botonCerrarSesion.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(Box.createRigidArea(new Dimension(10, 10)));
        add(botonCerrarSesion);
    }

    public JButton getBotonRegistrarAdopcion() {
        return botonRegistrarAdopcion;
    }
    public JButton getBotonCerrarSesion() {
        return botonCerrarSesion;
    }
    public JButton getBotonHistorial() {return botonHistorial;}
}
