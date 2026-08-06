package org.example.dao;

import org.example.config.Database;
import org.example.modelo.Adoptante;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdoptanteDAOImpl implements AdoptanteDAO {

    private final Connection connection;

    public AdoptanteDAOImpl() {
        this.connection = Database.getConnection();
    }

    @Override
    public void guardarAdoptante(Adoptante adoptante) {
        String sql = "INSERT INTO adoptante (dni, nombre, fechaNacimiento, direccion) VALUES (?, ?, ?, ?)";

        try(PreparedStatement stmt = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            stmt.setString(1, adoptante.getDni());
            stmt.setString(2, adoptante.getNombre());
            stmt.setDate(3, java.sql.Date.valueOf(adoptante.getFechaNacimiento()));
            stmt.setString(4, adoptante.getDireccion());
            stmt.executeUpdate();

            ResultSet rs = stmt.getGeneratedKeys();

            if (rs.next()) {
                adoptante.setId(rs.getInt(1));
            }

        }catch (SQLException e){
            throw new RuntimeException("Error al guardar adoptante", e);
        }
    }

    @Override
    public Adoptante buscarAdoptantePorDni(String dni) {
        String sql = "select * from adoptante where dni = ?";

        try(PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, dni);

            ResultSet res= stmt.executeQuery();

            if(res.next()){
                return new Adoptante(
                        res.getInt("id"),
                        res.getString("dni"),
                        res.getString("nombre"),
                        res.getDate("fechaNacimiento").toLocalDate(),
                        res.getString("direccion")
                );
            }
        }catch (SQLException e){
            throw new RuntimeException("Error al buscar adoptante", e);
        }
        return null;
    }

    @Override
    public void actualizarAdoptante(Adoptante adoptante) {
        String sql = "UPDATE adoptante SET direccion = ? WHERE id = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, adoptante.getDireccion());
            stmt.setInt(2, adoptante.getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar adoptante", e);
        }
    }


    @Override
    public Adoptante buscarAdoptantePorId(int id) {
        String sql = "SELECT * FROM adoptante WHERE id = ?";

        try(PreparedStatement stmt = connection.prepareStatement(sql)){
            stmt.setInt(1, id);

            ResultSet res = stmt.executeQuery();

            if(res.next()){
                return new Adoptante(
                        res.getInt("id"),
                        res.getString("dni"),
                        res.getString("nombre"),
                        res.getDate("fechaNacimiento").toLocalDate(),
                        res.getString("direccion")
                );
            }
        } catch(SQLException e){
            throw new RuntimeException("Error al buscar adoptante", e);
        }
        return null;
    }
}
