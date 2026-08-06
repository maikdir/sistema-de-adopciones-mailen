package org.example.dao;

import org.example.config.Database;
import org.example.modelo.*;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class AdopcionDaoImpl implements AdopcionDAO {
    private final Connection connection;

    public AdopcionDaoImpl(){
        this.connection = Database.getConnection();
    }

    @Override
    public void guardarAdopcion(Adopcion adopcion) {
        String sql = "INSERT INTO adopcion (adoptante_id, mascota_id, empleado_id) VALUES (?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, adopcion.getAdoptante().getId());
            stmt.setInt(2, adopcion.getMascota().getId());
            stmt.setInt(3, adopcion.getEmpleado().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar adopción", e);
        }
    }

    @Override
    public void eliminarAdopcion(int id) {
        String sql = "DELETE FROM adopcion WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setInt(1, id);
            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar adopción", e);
        }
    }

    @Override
    public void actualizarMascotaAdopcion(int adopcionId, int nuevaMascotaId) {
    String sql = "UPDATE adopcion SET mascota_id = ? WHERE id = ?";

    try (PreparedStatement stmt = connection.prepareStatement(sql)){
        stmt.setInt(1, nuevaMascotaId);
        stmt.setInt(2, adopcionId);
        stmt.executeUpdate();

    }catch (SQLException e) {
        throw new RuntimeException("Error al actualizar mascota de la adopción.", e);
    }

    }

    @Override
    public Adopcion buscarAdopcionPorId(int id) {
        String sql = """
            SELECT
                a.id AS adopcion_id,
                a.fecha,

                ad.id AS adoptante_id,
                ad.dni AS adoptante_dni,
                ad.nombre AS adoptante_nombre,
                ad.fechaNacimiento AS adoptante_fechaNacimiento,
                ad.direccion AS adoptante_direccion,

                m.id AS mascota_id,
                m.nombre AS mascota_nombre,
                m.fechaNacimiento AS mascota_fechaNacimiento,
                m.peso AS mascota_peso,
                m.especie AS mascota_especie,
                m.disponible AS mascota_disponible,

                e.id AS empleado_id,
                e.nombre AS empleado_nombre,
                e.usuario AS empleado_usuario,
                e.contrasena AS empleado_contrasena

            FROM adopcion a
            JOIN adoptante ad ON a.adoptante_id = ad.id
            JOIN mascota m ON a.mascota_id = m.id
            JOIN empleado e ON a.empleado_id = e.id
            WHERE a.id = ?
            """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, id);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Adoptante adoptante = new Adoptante(
                        rs.getInt("adoptante_id"),
                        rs.getString("adoptante_dni"),
                        rs.getString("adoptante_nombre"),
                        rs.getDate("adoptante_fechaNacimiento").toLocalDate(),
                        rs.getString("adoptante_direccion")
                );

                Mascota mascota = new Mascota(
                        rs.getInt("mascota_id"),
                        rs.getString("mascota_nombre"),
                        rs.getString("mascota_fechaNacimiento"),
                        rs.getDouble("mascota_peso"),
                        Especie.valueOf(rs.getString("mascota_especie"))
                );

                mascota.setDisponible(rs.getBoolean("mascota_disponible"));

                Empleado empleado = new Empleado(
                        rs.getInt("empleado_id"),
                        rs.getString("empleado_nombre"),
                        rs.getString("empleado_usuario"),
                        rs.getString("empleado_contrasena")
                );

                return mascota.crearAdopcion(adoptante, empleado);
            }

        } catch (SQLException e) {
            throw new RuntimeException("Error al buscar adopción por ID", e);
        }

        return null;
    }
}
