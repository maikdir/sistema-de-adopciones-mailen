package org.example.excepciones;

public class RequisitosCumplidosEx extends Exception{
    public RequisitosCumplidosEx(String s) {
        super("Todos los requisitos deben ser cumplidos para el adopcion ");
    }
}
