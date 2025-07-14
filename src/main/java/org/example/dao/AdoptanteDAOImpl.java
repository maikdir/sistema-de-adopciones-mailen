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
        String sql = "INSERT INTO adoptante (nombre, edad, direccion) VALUES (?, ?, ?)";
        try(PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, adoptante.getNombre());
            stmt.setInt(2, adoptante.getEdad());
            stmt.setString(3, adoptante.getDireccion());
            stmt.executeUpdate();
        }catch (SQLException e){
            throw new RuntimeException("Error al guardar adoptante", e);
        }
    }

    @Override
    public Adoptante buscarAdoptantePorNombre(String nombre) {
        String sql = "select * from adoptante where nombre = ?";
        try(PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, nombre);
            ResultSet res= stmt.executeQuery();
            if(res.next()){
                return new Adoptante(
                        res.getString("nombre"),
                        res.getInt("edad"),
                        res.getString("direccion")
                );
            }
        }catch (SQLException e){
            throw new RuntimeException("Error al buscar adoptante", e);
        }
        return null;
    }

    @Override
    public List<Adoptante> listarAdoptantes() {
        List<Adoptante> adoptantes = new ArrayList<>();
        String sql = "select * from adoptante";
        try(Statement stmt = connection.createStatement();
        ResultSet res = stmt.executeQuery(sql)){
            while (res.next()){
                adoptantes.add(new Adoptante(
                        res.getString("nombre"),
                        res.getInt("edad"),
                        res.getString("direccion")
                ));
            }
        }catch (SQLException e){
            throw new RuntimeException("Error al listar adoptantes", e);
        }
        return adoptantes;
    }
}
