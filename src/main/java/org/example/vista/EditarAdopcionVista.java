package org.example.vista;

import org.example.modelo.Mascota;

import javax.swing.*;
import java.lang.classfile.instruction.NewMultiArrayInstruction;
import java.util.List;
import java.util.Set;

public class EditarAdopcionVista extends JFrame {

    private JTextField campoDireccion;
    private JComboBox<Mascota> comboMascotas;
    private JButton btnGuardar;
    private JButton btnCancelar;

    public EditarAdopcionVista() {
        setTitle("Editar Adopcion");
        setSize(400, 250);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        campoDireccion = new JTextField();
        comboMascotas = new JComboBox<>();
        btnGuardar = new JButton("Guardar");
        btnCancelar = new JButton("Cancelar");

        add(new JLabel("Nueva direccion del adoptante"));
        add(campoDireccion);

        add(new JLabel("Nueva mascota del adoptante"));
        add(comboMascotas);

        JPanel panelBotones = new JPanel();
        panelBotones.add(btnGuardar);
        panelBotones.add(btnCancelar);
        add(panelBotones);

    }

    public void setDireccionActual(String direccion) {campoDireccion.setText(direccion);}
    public String getDireccion() { return campoDireccion.getText().trim();}
    public void cargarMascotas(List<Mascota> mascotas) {
        comboMascotas.removeAllItems();
        for (Mascota m : mascotas) {
            comboMascotas.addItem(m);
        }
    }
    public Mascota getMascotaSeleccionada() {return (Mascota) comboMascotas.getSelectedItem();}
    public JButton getBtnGuardar() {return btnGuardar;}
    public JButton getBtnCancelar() {return btnCancelar;}

}
