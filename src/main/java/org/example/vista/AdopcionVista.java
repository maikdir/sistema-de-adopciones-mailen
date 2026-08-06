package org.example.vista;

import org.example.modelo.Adoptante;
import org.example.modelo.Mascota;

import javax.swing.*;
import java.util.List;

public class AdopcionVista extends JFrame {


    private JPanel panelBuscarExistente;
    private JPanel panelDatosAdoptante;

    private JButton botonUsarExistente;
    private JButton botonBuscarPorDni;
    private JButton botonNuevoAdoptante;
    private JButton botonEditarDireccion;

    private JTextField campoDNI;
    private JTextField campoNombre;
    private JTextField campoFechaNacimiento;
    private JTextField campoDireccion;

    private JButton botonRegistrar;
    private JButton botonCancelar;
    private JComboBox<Mascota> comboMascotas;

    public AdopcionVista() {
        setTitle("Registrar Adopción");
        setSize(450, 430);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        botonUsarExistente = new JButton("Usar adoptante existente");
        botonNuevoAdoptante = new JButton("Crear nuevo adoptante");
        botonBuscarPorDni = new JButton("Buscar por DNI");

        botonEditarDireccion = new JButton("Editar dirección");
        botonEditarDireccion.setVisible(false);

        campoDNI = new JTextField(20);
        campoNombre = new JTextField(20);
        campoFechaNacimiento = new JTextField(20);
        campoDireccion = new JTextField(20);


        comboMascotas = new JComboBox<>();
        botonRegistrar = new JButton("Registrar");
        botonCancelar = new JButton("Cancelar");

        add(botonUsarExistente);
        add(botonNuevoAdoptante);

        panelBuscarExistente = new JPanel();
        panelBuscarExistente.setLayout(new BoxLayout(panelBuscarExistente, BoxLayout.Y_AXIS));
        panelBuscarExistente.add(new JLabel("DNI del adoptante existente:"));
        panelBuscarExistente.add(campoDNI);
        panelBuscarExistente.add(botonBuscarPorDni);
        panelBuscarExistente.setVisible(false);
        add(panelBuscarExistente);

        panelDatosAdoptante = new JPanel();
        panelDatosAdoptante.setLayout(new BoxLayout(panelDatosAdoptante, BoxLayout.Y_AXIS));

        panelDatosAdoptante.add(new JLabel("Nombre del adoptante:"));
        panelDatosAdoptante.add(campoNombre);

        panelDatosAdoptante.add(new JLabel("Fecha de nacimiento (YYYY-MM-DD):"));
        panelDatosAdoptante.add(campoFechaNacimiento);

        panelDatosAdoptante.add(new JLabel("Dirección del adoptante:"));
        panelDatosAdoptante.add(campoDireccion);
        panelDatosAdoptante.add(botonEditarDireccion);



        panelDatosAdoptante.setVisible(false);
        add(panelDatosAdoptante);

        add(new JLabel("Seleccione la mascota:"));
        add(comboMascotas);

        JPanel panelBotones = new JPanel();
        panelBotones.add(botonRegistrar);
        panelBotones.add(botonCancelar);
        add(panelBotones);
    }

    public void mostrarBotonEditarDireccion(boolean mostrar) {
        botonEditarDireccion.setVisible(mostrar);
        revalidate();
        repaint();
    }

    public JButton getBotonEditarDireccion() {
        return botonEditarDireccion;
    }

    public void habilitarSoloDireccion() {
        campoDNI.setEnabled(false);
        campoNombre.setEnabled(false);
        campoFechaNacimiento.setEnabled(false);
        campoDireccion.setEnabled(true);
    }

    public void mostrarPanelExistente() {
        panelBuscarExistente.setVisible(true);
        panelDatosAdoptante.setVisible(false);
        botonBuscarPorDni.setVisible(true);

        mostrarBotonEditarDireccion(false);
        limpiarDatosAdoptante();
        campoDNI.setEnabled(true);

        revalidate();
        repaint();
    }

    public void mostrarPanelNuevo() {
        panelBuscarExistente.setVisible(true);
        panelDatosAdoptante.setVisible(true);
        botonBuscarPorDni.setVisible(false);

        limpiarDatosAdoptante();
        habilitarCamposAdoptante(true);
        mostrarBotonEditarDireccion(false);

        revalidate();
        repaint();
    }

    public void mostrarDatosAdoptanteExistente() {
        panelDatosAdoptante.setVisible(true);
        campoDNI.setEnabled(false);
        campoNombre.setEnabled(false);
        campoFechaNacimiento.setEnabled(false);
        campoDireccion.setEnabled(false);
        mostrarBotonEditarDireccion(true);

        revalidate();
        repaint();
    }



    public void cargarMascotas(List<Mascota> mascotas) {
        comboMascotas.removeAllItems();
        for (Mascota m : mascotas) {
            comboMascotas.addItem(m);
        }
    }


    public void completarDatosAdoptante(Adoptante adoptante) {
        campoDNI.setText(adoptante.getDni());
        campoNombre.setText(adoptante.getNombre());
        campoFechaNacimiento.setText(adoptante.getFechaNacimiento().toString());
        campoDireccion.setText(adoptante.getDireccion());
    }

    public void limpiarDatosAdoptante() {
        campoDNI.setText("");
        campoNombre.setText("");
        campoFechaNacimiento.setText("");
        campoDireccion.setText("");
    }

    public void habilitarCamposAdoptante(boolean habilitar) {
        campoDNI.setEnabled(habilitar);
        campoNombre.setEnabled(habilitar);
        campoFechaNacimiento.setEnabled(habilitar);
        campoDireccion.setEnabled(habilitar);
    }


    public Mascota getMascotaSeleccionada() {
        return (Mascota) comboMascotas.getSelectedItem();
    }

    public JButton getBotonUsarExistente() {
        return botonUsarExistente;
    }

    public JButton getBotonNuevoAdoptante() {
        return botonNuevoAdoptante;
    }

    public JButton getBotonBuscarPorDni() {
        return botonBuscarPorDni;
    }
    public JTextField getCampoDNI() {
        return campoDNI;
    }

    public JTextField getCampoNombre() {
        return campoNombre;
    }

    public JTextField getCampoFechaNacimiento() {
        return campoFechaNacimiento;
    }

    public JTextField getCampoDireccion() {
        return campoDireccion;
    }

    public JButton getBotonRegistrar() {
        return botonRegistrar;
    }

    public JButton getBotonCancelar() {
        return botonCancelar;
    }


}