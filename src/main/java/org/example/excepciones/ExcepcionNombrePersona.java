package org.example.excepciones;

public class ExcepcionNombrePersona extends Exception {
    public ExcepcionNombrePersona() {
        super("La persona no tiene un nombre valido");
    }
}
