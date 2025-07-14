package org.example.vista;

import org.example.modelo.Mascota;

import javax.swing.*;
import java.util.List;

public class AdopcionVista extends JFrame {
    private JTextField campoNombre;
    private JTextField campoEdad;
    private JTextField campoDireccion;
    private JButton botonRegistrar;
    private JComboBox<Mascota> comboMascotas;

    public AdopcionVista() {
        setTitle("Registrar Adopción");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS)); // usa el layout principal

        campoNombre = new JTextField(20);
        campoEdad = new JTextField(20);
        campoDireccion = new JTextField(20);
        comboMascotas = new JComboBox<>();
        botonRegistrar = new JButton("Registrar");

        add(new JLabel("Nombre del adoptante:"));
        add(campoNombre);

        add(new JLabel("Edad del adoptante:"));
        add(campoEdad);

        add(new JLabel("Dirección del adoptante:"));
        add(campoDireccion);

        add(new JLabel("Seleccione la mascota:"));
        add(comboMascotas);

        add(botonRegistrar);
    }

    public void cargarMascotas(List<Mascota> mascotas) {
        comboMascotas.removeAllItems();
        for (Mascota m : mascotas) {
            comboMascotas.addItem(m);
        }
    }

    public Mascota getMascotaSeleccionada() {
        return (Mascota) comboMascotas.getSelectedItem();
    }

    public JTextField getCampoNombre() { return campoNombre; }
    public JTextField getCampoEdad() { return campoEdad; }
    public JTextField getCampoDireccion() { return campoDireccion; }
    public JButton getBotonRegistrar() { return botonRegistrar; }
}
