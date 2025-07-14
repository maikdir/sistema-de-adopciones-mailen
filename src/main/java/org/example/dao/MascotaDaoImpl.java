package org.example.dao;

import org.example.config.Database;
import org.example.modelo.Especie;
import org.example.modelo.Mascota;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MascotaDaoImpl implements MascotaDAO{

    private final Connection connection;

    public MascotaDaoImpl() {
        this.connection = Database.getConnection();
    }
    @Override
    public void guardar(Mascota mascota) {
        String sql = "INSERT into mascota (nombre, fechaNacimiento, peso, especie) VALUES (?,?,?,?)";
        try(PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, mascota.getNombreMascota());
            stmt.setString(2, mascota.getFechaDeNacimiento());
            stmt.setDouble(3, mascota.getPeso());
            stmt.setString(4, mascota.getEspecie().name());
            stmt.executeUpdate();
        }catch(SQLException e){
            throw new RuntimeException("Error al guardar mascota" , e);
        }
    }

    @Override
    public Mascota buscarMascota(String nombre) {
        String sql = "SELECT * FROM mascota WHERE nombre = ?";
        try(PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, nombre);
            ResultSet res = stmt.executeQuery();
            if(res.next()){
                return new Mascota(
                        res.getString("nombre"),
                        res.getString("fechaNacimiento"),
                        res.getDouble("peso"),
                        Especie.valueOf(res.getString("especie"))
                );
            }
        }catch(SQLException e){
            throw new RuntimeException("Error al buscar mascota" , e);
        }
        return null;
    }

    @Override
    public List<Mascota> listarMascotas() {
        List<Mascota> lista= new ArrayList<>();
        String sql = "SELECT * FROM mascota";
        try(Statement stmt = connection.createStatement();
            ResultSet res = stmt.executeQuery(sql)){
            while (res.next()) {
                lista.add(new Mascota(
                        res.getString("nombre"),
                        res.getString("fechaNacimiento"),
                        res.getDouble("peso"),
                        Especie.valueOf(res.getString("especie"))
                ));
            }
        }catch(SQLException e){
             throw new RuntimeException("Error al enlistar mascotas", e);
            }
        return lista;
    }
    @Override
    public void eliminarMascota(String nombre) {
        String sql = "DELETE FROM mascota WHERE nombre = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, nombre);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar mascota", e);
        }
    }

}
