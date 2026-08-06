package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseCarga {

    public static void createDatabase() {

        try{
            Connection con = Database.getConnection();
            Statement stmt = con.createStatement();

            stmt.execute("CREATE TABLE IF NOT EXISTS empleado ("+

                    "id IDENTITY PRIMARY KEY, " +
                    "nombre VARCHAR(100), " +
                    "usuario VARCHAR(50), "+
                    "contrasena VARCHAR(50))");

            stmt.execute("CREATE TABLE IF NOT EXISTS adoptante (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "dni VARCHAR(15), "+
                    "nombre VARCHAR(100), " +
                    "fechaNacimiento DATE," +
                    "direccion VARCHAR(100))");

            stmt.execute("CREATE TABLE IF NOT EXISTS mascota (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "nombre VARCHAR(100), " +
                    "especie VARCHAR(50), " +
                    "fechaNacimiento DATE, " +
                    "peso DOUBLE," +
                    "disponible BOOLEAN, " +
                    "cuidadosEspecie VARCHAR(255))");

            stmt.execute("CREATE TABLE IF NOT EXISTS adopcion (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "adoptante_id INT, " +
                    "mascota_id INT, " +
                    "empleado_id INT, " +
                    "fecha TIMESTAMP DEFAULT CURRENT_TIMESTAMP, " +
                    "FOREIGN KEY (adoptante_id) REFERENCES adoptante(id), " +
                    "FOREIGN KEY (mascota_id) REFERENCES mascota(id), " +
                    "FOREIGN KEY (empleado_id) REFERENCES empleado(id))");



            stmt.execute("INSERT INTO empleado (nombre, usuario, contrasena) " +
                    "SELECT 'Mailen', 'mailen', '123' " +
                    "WHERE NOT EXISTS (SELECT 1 FROM empleado WHERE usuario = 'mailen')");

            System.out.println("Tablas creadas correctamente");

        } catch (SQLException e) {
           throw new RuntimeException("Error creating database");
        }
        }


    }

