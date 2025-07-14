package org.example.dao;

import org.example.config.Database;
import org.example.modelo.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdopcionDaoImpl implements AdopcionDAO {
    private final Connection connection;

    public AdopcionDaoImpl(){
        this.connection = Database.getConnection();
    }

    @Override
    public void guardarAdopcion(Adopcion adopcion) {
        String sql = "INSERT INTO adopcion (nombre_mascota, nombre_adoptante, nombre_empleado) VALUES (?,?,?) ";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, adopcion.getMascota().getNombreMascota());
            stmt.setString(2, adopcion.getAdoptante().getNombre());
            stmt.setString(3, EmpleadoLogueado.getInstance().getEmpleado().getContrasena());
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar adopción");
        }
    }
    @Override
    public List<Adopcion> obtenerAdopciones() {
        List<Adopcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM adopcion";
        try(Statement stmt = connection.createStatement();
            ResultSet res= stmt.executeQuery(sql)){
            while (res.next()){
                Mascota mascota = new Mascota(res.getString("nombre_mascota"));
                Adoptante adoptante = new Adoptante(res.getString("nombre_adoptante"),0, "");
                Empleado empleado = new Empleado (res.getString("nombre_empleado"), "usuario", "contrasena");
                Adopcion adopcion = mascota.crearAdopcion(adoptante, empleado);
                lista.add(adopcion);
            }
        }catch (SQLException e){
            throw new RuntimeException("Error al obtener los adopciones", e);
        }
        return lista;
    }
}
