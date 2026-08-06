package org.example.controlador;

import org.example.modelo.EmpleadoLogueado;
import org.example.vista.AdopcionVista;
import org.example.vista.InicioSesionVista;
import org.example.vista.MenuVista;

public class MenuController {

    private MenuVista vistaMenu;

    public MenuController (String nombreEmpleado){
        vistaMenu = new MenuVista(nombreEmpleado);
        vistaMenu.setVisible(true);

        vistaMenu.getBotonRegistrarAdopcion().addActionListener(e->{
            vistaMenu.dispose();
            new AdopcionController(new AdopcionVista());
        });

        vistaMenu.getBotonHistorial().addActionListener(e -> {
            new HistorialAdopcionController();
        });

        vistaMenu.getBotonCerrarSesion().addActionListener(e->{
            EmpleadoLogueado.getInstance().cerrarSesion();
            new InicioSesionController(new InicioSesionVista());
        });
    }
}
