package org.example.modelo;

public interface MascotaI {
    String getNombreMascota();

    String getFechaDeNacimiento();

    double getPeso();

    String getCuidadosEspecie();

    void cambiarEstado(EstadoI estado);

   boolean quiereJugar();

    void  mostrarRecomendaciones();

    void registrarTemperatura(double temperatura);

    void mostrarEstado();




}

