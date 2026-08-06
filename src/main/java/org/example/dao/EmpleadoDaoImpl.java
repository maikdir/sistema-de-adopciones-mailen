package org.example.dao;

import org.example.config.Database;
import org.example.modelo.Empleado;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmpleadoDaoImpl implements EmpleadoDAO{

    private final Connection connection;

    public EmpleadoDaoImpl() {
        this.connection = Database.getConnection();

    }
    @Override
    public void guardar(Empleado emp) {
        String sql = "INSERT INTO empleado (nombre, usuario, contrasena) VALUES (?,?,?)";
        try (PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, emp.getNombre());
            stmt.setString(2,emp.getUsuario());
            stmt.setString(3, emp.getContrasena());
            stmt.executeUpdate();
        } catch(SQLException e){
            throw new RuntimeException( "Error al guardar empleado", e);
        }

    }

    @Override
    public Empleado buscarPorUsuario(String usuario) {
        String sql = "SELECT * FROM empleado WHERE usuario = ?";
        try(PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, usuario);
            ResultSet res = stmt.executeQuery();
            if (res.next()) {
                return new Empleado(
                        res.getInt("id"),
                        res.getString("nombre"),
                        res.getString("usuario"),
                        res.getString("contrasena")
                );
            }
        } catch (SQLException e){
                throw new RuntimeException("Error al buscar empleado" , e);
            }
        return null;
    }

    @Override
    public List<Empleado> obtenerTodos() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM empleado";
        try(Statement stmt = connection.createStatement();
            ResultSet res = stmt.executeQuery(sql)){
            while (res.next()) {
                lista.add(
                        new Empleado(
                                res.getInt("id"),
                                res.getString("nombre"),
                                res.getString("usuario"),
                                res.getString("contrasena")
                        )
                );
            }
        }catch(SQLException e){
            throw new RuntimeException("Error al obtener todos los empleados", e);
        }
        return lista;
    }

    @Override
    public Empleado buscarPorCredenciales(String usuario, String contrasena) {
        String sql = "SELECT * FROM empleado WHERE usuario = ? AND contrasena = ?";
        try(PreparedStatement stmt= connection.prepareStatement(sql)){
            stmt.setString(1, usuario);
            stmt.setString(2, contrasena);
            ResultSet res= stmt.executeQuery();

            if (res.next()){
                return new Empleado(
                        res.getInt("id"),
                        res.getString("nombre"),
                        res.getString("usuario"),
                        res.getString("contrasena")
                );
            }
        }catch(SQLException e){
            throw new RuntimeException("Error al buscar empleado" , e);
        }
        return null;
    }
}
