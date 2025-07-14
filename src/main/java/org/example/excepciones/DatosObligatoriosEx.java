package org.example.excepciones;

public class DatosObligatoriosEx extends Exception {
    public DatosObligatoriosEx() {
        super("Faltan datos obligatorios: ");
    }
    public DatosObligatoriosEx(String mensaje) {
        super(mensaje);
    }
}
