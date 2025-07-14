package org.example.vista;

import javax.swing.*;
import java.awt.*;

public class RegistroVista extends JFrame {

    private JTextField campoNombre;
    private JTextField campoUsuario;
    private JPasswordField campoContrasena;
    private JButton botonRegistrar;
    private JButton botonVolver;

    public RegistroVista() {
        setTitle("Registro de Empleado");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel panel = new JPanel(new GridLayout(6, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        campoNombre = new JTextField();
        campoUsuario = new JTextField();
        campoContrasena = new JPasswordField();
        botonRegistrar = new JButton("Registrar");
        botonVolver = new JButton("Volver");

        panel.add(new JLabel("Nombre completo:"));
        panel.add(campoNombre);
        panel.add(new JLabel("Usuario:"));
        panel.add(campoUsuario);
        panel.add(new JLabel("Contraseña:"));
        panel.add(campoContrasena);

        JPanel botones = new JPanel(new FlowLayout());
        botones.add(botonRegistrar);
        botones.add(botonVolver);

        add(panel, BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
    }

    public String getNombre() {
        return campoNombre.getText();
    }

    public String getUsuario() {
        return campoUsuario.getText();
    }

    public String getContrasena() {
        return new String(campoContrasena.getPassword());
    }

    public JButton getBotonRegistrar() {
        return botonRegistrar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
}
