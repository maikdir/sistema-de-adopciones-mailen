import org.example.modelo.Elemento;
import org.example.modelo.Especie;
import org.example.modelo.Mascota;
import org.example.contenedor.Contenedor;
import org.example.contenedor.ContenidoI;
import org.junit.jupiter.api.Test;

public class ContenedorTest {

    @Test
    public void ContenedorTest() {
        Contenedor contenedor = new Contenedor();

        if (contenedor.esVacio()){
            System.out.println("Inicialmente vacio");
        }else{
            System.out.println("Debería estar vacio");
        }


        Especie especie = new Especie("Perro", "Cuidados normales");
        Mascota mascota = new Mascota("Toby", "01/01/2020", 10.5, especie);
        Elemento elemento = new Elemento("Cosa");
        contenedor.agregarContenido(mascota);
        if (contenedor.esMascota()){
            System.out.println("El contenido es una mascota");
        }else{
            System.out.println("El contenido es "+ elemento.getDetalle());
        }

        Elemento camita = new Elemento("Camita suave para dormir");
        contenedor.agregarContenido(camita);

        ContenidoI actual = contenedor.obtenerContenido();

    }
    }

