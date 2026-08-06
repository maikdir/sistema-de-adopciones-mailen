package org.example.modelo;

public class Empleado {
    private int id;
    private final String nombre;
    private final String usuario;
    private final String contrasena;

    public Empleado(int id, String unNombre, String usuario, String contrasena){
        this.id = id;
        this.nombre = unNombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public Empleado(String nombre, String usuario, String contrasena) {
        this.nombre = nombre;
        this.usuario = usuario;
        this.contrasena = contrasena;
    }
    public int getId() {return id;}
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
