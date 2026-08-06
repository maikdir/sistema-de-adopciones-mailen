package org.example.modelo;

import org.example.excepciones.DatosObligatoriosEx;

import java.time.LocalDate;
import java.time.Period;

public class Adoptante{
    private int id;
    private String dni;
    private final String nombre;
    private LocalDate fechaNacimiento;
    private String direccion;

    public Adoptante(String dni, String nombre, LocalDate fechaNacimiento, String unaDireccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.fechaNacimiento= fechaNacimiento;
        this.direccion = unaDireccion;
    }

    public Adoptante(int id, String dni, String nombre, LocalDate fechaNacimiento, String direccion) {
        this.id = id;
        this.dni = dni;
        this.nombre = nombre;
        this.fechaNacimiento = fechaNacimiento;
        this.direccion = direccion;
    }

    public String getNombre() {return nombre;}

    public String getDni() {return dni;}
    public void setDni(String dni) {this.dni = dni;}

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }
    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }
    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void validarDatos() throws DatosObligatoriosEx {
        if (dni == null|| dni.isEmpty()) {
            throw new DatosObligatoriosEx("El DNI es obligatorio");
        }
        if (nombre == null || nombre.isEmpty()) {
            throw new DatosObligatoriosEx("El nombre del adoptante es obligatorio");
        }
        if (getEdad() < 18) {
            throw new DatosObligatoriosEx("El adoptante debe ser mayor de edad");
        }
        if (direccion == null || direccion.isEmpty()) {
            throw new DatosObligatoriosEx("La direccion del adoptante es obligatoria");
        }
    }

    @Override
    public String toString() {
        return  nombre + ", " + dni ;
    }
}
