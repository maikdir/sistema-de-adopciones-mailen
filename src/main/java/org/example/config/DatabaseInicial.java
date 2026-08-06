package org.example.config;

import org.example.modelo.Especie;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class DatabaseInicial {
    public static void cargarDatosIniciales(Connection connection) {
        cargarMascotas(connection);
    }

    private static void cargarMascotas(Connection connection) {
        String sql = "INSERT INTO mascota (nombre, fechaNacimiento, peso, especie, disponible, cuidadosEspecie) " +
                "SELECT ?, ?, ?, ?, ?, ? " + "WHERE NOT EXISTS (SELECT 1 FROM mascota WHERE nombre = ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            Object[][] mascotas = {
                    {"Luna", "2022-03-12", 5.4, Especie.PERRO, true, "Sacar a pasear diariamente."},
                    {"Max", "2021-11-05", 6.0, Especie.PERRO, true, "Alimentación balanceada."},
                    {"Rocky", "2020-06-22", 7.5, Especie.PERRO, true, "Revisión veterinaria mensual."},
                    {"Milo", "2023-01-01", 3.2, Especie.GATO, true, "Juguetes y rascadores."},
                    {"Mía", "2021-08-17", 2.8, Especie.GATO, true, "Revisión de uñas mensual."},
                    {"Simba", "2022-05-10", 4.0, Especie.GATO, true, "Zona tranquila para dormir."},
                    {"Bunny", "2020-10-15", 1.2, Especie.CONEJO, true, "Jaula limpia todos los días."},
                    {"Nube", "2023-03-20", 1.0, Especie.CONEJO, true, "Alimento rico en fibra."},
                    {"Pelusa", "2022-12-01", 1.5, Especie.CONEJO, true, "Evitar corrientes de aire."}
            };

            for (Object[] m : mascotas) {
                stmt.setString(1, (String) m[0]);
                stmt.setString(2, (String) m[1]);
                stmt.setDouble(3, (Double) m[2]);
                stmt.setString(4, ((Especie) m[3]).name());
                stmt.setBoolean(5, (Boolean) m[4]);
                stmt.setString(6, (String) m[5]);

                stmt.setString(7, (String) m[0]);

                stmt.executeUpdate();
            }

        } catch (SQLException e) {
            System.out.println("Error al insertar mascotas: " + e.getMessage());
        }
    }

}
