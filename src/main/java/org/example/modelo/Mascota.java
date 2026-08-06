package org.example.modelo;
import org.example.factory.AdopcionConejoFactory;
import org.example.factory.AdopcionFactory;
import org.example.factory.AdopcionGatoFactory;
import org.example.factory.AdopcionPerroFactory;

import java.util.List;

public class Mascota implements MascotaI{
    private int id;
    private String nombreMascota;
    private String fechaDeNacimiento;
    private double peso;
    private Especie especie;
    private String cuidadosEspecie;
    private EstadoI estado;
    private double temperatura;
    private boolean disponible= true;
    private AdopcionFactory adopcionFactory;


    public Mascota(int id, String unNombreMascota, String unaFechaDeNacimiento, double unPeso, Especie unaEspecie) {
        this.id = id;
        this.nombreMascota = unNombreMascota;
        this.fechaDeNacimiento = unaFechaDeNacimiento;
        this.peso = unPeso;
        this.especie = unaEspecie;
        this.estado= new EstadoSaludable();
        this.temperatura= 37.5;
        asignarFactory();

    }
    public Mascota(String nombre, String fechaNacimiento, double peso, Especie especie) {
        this.nombreMascota = nombre;
        this.fechaDeNacimiento = fechaNacimiento;
        this.peso = peso;
        this.especie = especie;
        asignarFactory();
    }
    public Mascota (String nombre){
        this.nombreMascota = nombre;
    }

    public String getNombreMascota() {
        return nombreMascota;
    }
    public String getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }
    public double getPeso() {
        return peso;
    }
    public Especie getEspecie() {
        return especie;
    }
    public String getCuidadosEspecie() {
        switch (especie) {
            case PERRO:
                return "Proporcionar la vacuna antirrabica y desparacitar";
            case GATO:
                return "Proporcionar rascador y vacunación regular";
            case CONEJO:
                return "Mantener jaula limpia y dieta balanceada";
            default:
                return "Cuidado general según especie";
        }
    }
    public EstadoI getEstado() {return estado;}
    public int getId() {return id;
    }
@Override
public void cambiarEstado(EstadoI nuevoEstado) {
    this.estado = nuevoEstado;
    System.out.println(this.nombreMascota +" ha cambiando de estado a " + nuevoEstado.getDescripcion());
}

public boolean quiereJugar(){
    return estado.quiereJugar();
}

public void  mostrarRecomendaciones(){
    System.out.println("Recomendaciones para "+this.nombreMascota + ":");
    List<String> recomendaciones= estado.recomendaciones(cuidadosEspecie);
    for (String recomendacion : recomendaciones) {
        System.out.println("- "+ recomendacion);
    }
}

public void registrarTemperatura(double temperaturaNueva){
    this.temperatura = temperaturaNueva;
    System.out.println("Temperatura registrada: " + temperaturaNueva+ "°C");
    estado.registrarTemperatura(this, temperaturaNueva);
}
public void mostrarEstado(){
    System.out.println(estado.getDescripcion());
    System.out.println("Quiere jugar?" + (quiereJugar() ? "Yes" : "No"));
}

    private void asignarFactory(){
        switch (this.especie){
            case PERRO -> this.adopcionFactory = new AdopcionPerroFactory();
            case GATO -> this.adopcionFactory = new AdopcionGatoFactory();
            case CONEJO -> this.adopcionFactory = new AdopcionConejoFactory();
            default -> throw new IllegalArgumentException("No hay factory definida para " + this.especie);
        }
    }

    public Adopcion crearAdopcion(Adoptante adoptante, Empleado empleado){
        return adopcionFactory.crearAdopcion(adoptante, this, empleado);
    }
    public double getTemperatura() {
        return temperatura;
    }

    @Override
    public String toString() {
        return nombreMascota;
    }
    public boolean estaDisponibleParaAdopcion() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
}



