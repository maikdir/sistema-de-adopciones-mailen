package org.example.app;

import org.example.config.Database;
import org.example.config.DatabaseCarga;
import org.example.config.DatabaseInicial;
import org.example.modelo.Empleado;
import org.example.modelo.EmpleadoLogueado;
import org.example.vista.AdopcionVista;
import org.example.vista.InicioSesionVista;
import org.example.controlador.InicioSesionController;
import org.h2.tools.Server;

import java.sql.Connection;
import java.sql.SQLException;

public class Main {
    public static void main(String[] args) {
        try{
            Connection connection = Database.getConnection();
            System.out.println("Conectado com sucesso a la base de datos");

            DatabaseCarga.createDatabase();
            System.out.println("Tablas creadas correctamente");

            DatabaseInicial.cargarDatosIniciales(connection);
            System.out.println("Datos cargados con éxito.");

            //Server.createWebServer("-web", "-webAllowOthers", "-webPort", "8082").start();
            System.out.println("Consola web de H2 iniciada en: http://localhost:8082");

            Empleado empleado = new Empleado("Mailen", "mailen", "123");
            EmpleadoLogueado.getInstance().setEmpleado(empleado);
            System.out.println("Empleado por defecto cargado: " + empleado.getNombre());

            new InicioSesionController(new InicioSesionVista());

        }catch (Exception e){
            System.out.println("Error al correr main." +e.getMessage());
        }
    }

}
