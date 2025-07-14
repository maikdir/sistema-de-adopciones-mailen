package org.example.modelo;

import org.example.excepciones.DatosObligatoriosEx;
import org.example.excepciones.MascotaNoEncontradaEx;
import org.example.excepciones.RequisitosCumplidosEx;

public interface AdopcionI {
    Adoptante getAdoptante();
    Mascota getMascota();
    Empleado getEmpleado();
    public void registrar() throws DatosObligatoriosEx, MascotaNoEncontradaEx, RequisitosCumplidosEx;
    void verificarDatos() throws DatosObligatoriosEx, MascotaNoEncontradaEx, RequisitosCumplidosEx;
    void verificarDisponibilidad() throws MascotaNoEncontradaEx;
    void verificarRequisitosEspecificos() throws RequisitosCumplidosEx;
    void ofrecerRecomendacionesAdicionales();
}
