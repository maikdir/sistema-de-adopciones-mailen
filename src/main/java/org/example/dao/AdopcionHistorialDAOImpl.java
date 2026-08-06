package org.example.dao;

import org.example.config.Database;
import org.example.modelo.AdopcionData;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class AdopcionHistorialDAOImpl implements AdopcionHistorialDAO {

    private Connection con;
    public AdopcionHistorialDAOImpl() {
        this.con = Database.getConnection();
    }

    @Override
    public List<AdopcionData> obtenerHistorial() {
        List<AdopcionData> historial = new ArrayList<>();

        String sql = """
        SELECT
            a.id AS adopcion_id,
            a.adoptante_id,
            a.mascota_id,
            a.empleado_id,
            ad.nombre AS adoptante,
            ad.direccion AS direccion,
            m.nombre AS mascota,
            e.nombre AS empleado,
            a.fecha AS fecha
        FROM adopcion a
        JOIN adoptante ad ON a.adoptante_id = ad.id
        JOIN mascota m ON a.mascota_id = m.id
        JOIN empleado e ON a.empleado_id = e.id
        ORDER BY a.id
        """;

        try (
                Statement stmt = con.createStatement();
                ResultSet rs = stmt.executeQuery(sql)
        ) {

            while (rs.next()) {

                historial.add(
                        new AdopcionData(
                                rs.getInt("adopcion_id"),
                                rs.getInt("adoptante_id"),
                                rs.getInt("mascota_id"),
                                rs.getInt("empleado_id"),
                                rs.getString("adoptante"),
                                rs.getString("mascota"),
                                rs.getString("empleado"),
                                rs.getString("fecha"),
                                rs.getString("direccion")
                        )
                );
            }

        } catch (Exception e) {
            throw new RuntimeException("Error al obtener historial", e);
        }

        return historial;
    }


}
