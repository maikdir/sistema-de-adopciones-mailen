package org.example.vista;

import org.example.modelo.AdopcionData;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class HistorialAdopcionVista extends JFrame {

    private JList<AdopcionData> listaAdopciones;
    private DefaultListModel<AdopcionData> listaAdopcionesModel;
    private JButton btnEditar;
    private JButton btnCerrar;
    private JButton btnEliminar;
    private JButton btnTicket;

    public HistorialAdopcionVista() {
        setTitle("Historial de Adopciones");
        setSize(700,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10,10));

        listaAdopcionesModel = new DefaultListModel<>();
        listaAdopciones = new JList<>(listaAdopcionesModel);

        btnEditar = new JButton("Editar adopción");
        btnCerrar = new JButton("Cerrar");
        btnEliminar = new JButton("Eliminar adopción");
        btnTicket = new JButton("Ver ticket");

        JPanel panelBotones = new JPanel();

        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnTicket);
        panelBotones.add(btnCerrar);

        add(new JScrollPane(listaAdopciones), BorderLayout.CENTER);
        add(panelBotones, BorderLayout.SOUTH);

    }


    public void cargarAdopciones(List<AdopcionData> adopciones){
        listaAdopcionesModel.clear();

        for(AdopcionData adopcion: adopciones){
            listaAdopcionesModel.addElement(adopcion);
        }
    }

    public JButton getBtnEditar() {return btnEditar; }
    public JButton getBtnCerrar() {return btnCerrar;}
    public JButton getBtnEliminar() {return btnEliminar;}
    public JButton getBtnTicket() {return btnTicket;}
    public AdopcionData getAdopcionSeleccionada() {return listaAdopciones.getSelectedValue();}
}
