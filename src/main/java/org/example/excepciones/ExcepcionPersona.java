package org.example.excepciones;

public class ExcepcionPersona extends Exception {
    public ExcepcionPersona() {
        super("Persona no encontrada");
    }
}
