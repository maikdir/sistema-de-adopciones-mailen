package org.example.contenedor;

public class Contenedor{
    private ContenidoI contenido;

    public void agregarContenido(ContenidoI unContenido){
        if (contenido!=null){
            System.out.println("Contenedor lleno");
        }
        else{
            this.contenido = unContenido;
            System.out.println("Contenido agregado");
        }
    }
    public ContenidoI obtenerContenido(){
        return contenido;
    }
    public boolean esVacio(){
        return contenido == null;
    }

    public boolean esMascota() {
        return !esVacio() && contenido.esMascota();
    }

    public boolean esElemento() {
        return!esVacio() && contenido.esElemento();
    }
}
