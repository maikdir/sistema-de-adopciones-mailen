package org.example.modelo;

import org.example.excepciones.DatosObligatoriosEx;

public class Adoptante{
    private final String nombre;
    private final int edad;
    private final String direccion;

    public Adoptante(String unNombre, int unaEdad, String unaDireccion) {
        this.nombre = unNombre;
        this.edad = unaEdad;
        this.direccion = unaDireccion;
    }

    public String getNombre() {return nombre;}
    public int getEdad() {return edad;}
    public String getDireccion() {
        return direccion;
    }

    public void validarDatos() throws DatosObligatoriosEx {
        if (nombre == null || nombre.isEmpty()) {
            throw new DatosObligatoriosEx("El nombre del adoptante es obligatorio");
        }
        if (edad < 18) {
            throw new DatosObligatoriosEx("El adoptante debe ser mayor de edad");
        }
        if (direccion == null || direccion.isEmpty()) {
            throw new DatosObligatoriosEx("La direccion del adoptante es obligatoria");
        }
    }
}
