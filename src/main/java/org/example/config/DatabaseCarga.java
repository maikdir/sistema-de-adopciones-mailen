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
                    "nombre VARCHAR(100), " +
                    "edad INT, " +
                    "direccion VARCHAR(100))");

            stmt.execute("CREATE TABLE IF NOT EXISTS mascota (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "nombre VARCHAR(100), " +
                    "especie VARCHAR(50), " +
                    "fechaNacimiento DATE, " +
                    "peso DOUBLE)");

            stmt.execute("CREATE TABLE IF NOT EXISTS adopcion (" +
                    "id IDENTITY PRIMARY KEY, " +
                    "nombre_mascota VARCHAR(100), " +
                    "nombre_adoptante VARCHAR(100), " +
                    "nombre_empleado VARCHAR(100))");

            System.out.println("Tablas creadas correctamente");

        } catch (SQLException e) {
           throw new RuntimeException("Error creating database");
        }
        }
    }

