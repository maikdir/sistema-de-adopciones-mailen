package org.example.modelo;

public class Empleado {
    private final String nombre;
    private final String usuario;
    private final String contrasena;

    public Empleado(String unNombre, String usuario, String contrasena){
        this.nombre = unNombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public String getNombre() {
        return nombre;
    }
    public String getUsuario() {
        return usuario;
    }
    public String getContrasena(){
        return contrasena;
    }

}
