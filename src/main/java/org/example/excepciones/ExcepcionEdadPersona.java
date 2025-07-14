package org.example.excepciones;

public class ExcepcionEdadPersona extends Exception {
  public ExcepcionEdadPersona() {
    super("La persona no tiene una edad valida");
  }
}
