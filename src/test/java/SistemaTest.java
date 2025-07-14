import org.example.excepciones.DatosObligatoriosEx;
import org.example.excepciones.MascotaNoEncontradaEx;
import org.example.excepciones.RequisitosCumplidosEx;
import org.example.modelo.*;
import org.junit.jupiter.api.Test;

import java.util.List;

public class SistemaTest {

    @Test
    public void testAdopcionCompleta() throws DatosObligatoriosEx, MascotaNoEncontradaEx, RequisitosCumplidosEx {

        // Crear objetos ficticios
        Especie especie = new Especie("Gato", "Vacunar, alimentar y dar amor");
        Adoptante adop = new Adoptante("Mailen", 21, "JR de Velazo");
        Mascota mascota = new Mascota("Eva", "1/03/2022", 4, especie);
        Empleado emp = Empleado.getInstance("Mailen", 21, "Underpaid employee");

        // Crear una adopción concreta
        Adopcion adopcion = new AdopcionGato(adop, mascota, emp);


        try{
            adopcion.procesarAdopcion();
            List<Adopcion> lista = Veterinaria.getAdopciones();
            System.out.println("✔ Total adopciones registradas: " + lista.size());

            if (!lista.isEmpty()) {
                System.out.println("✔ La adopción fue registrada correctamente.");
                Ticket ticket = new Ticket(adopcion);
                ticket.imprimirAdopcion();
            } else {
                System.out.println("La adopción NO fue registrada.");
            }

            // Verificar pasos
            if (adopcion.getPasosAdopcion().size() >= 4) {
                System.out.println("✔ Se registraron pasos en la adopción.");
            } else {
                System.out.println("Faltan pasos de adopción.");
            }
        } catch (DatosObligatoriosEx | MascotaNoEncontradaEx | RequisitosCumplidosEx e) {
            System.out.println("Error al procesar la adopción: " + e.getMessage());
        }

    }
}
