package pruebas;

import static org.junit.Assert.*; 
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import modelo.Actor;
import modelo.Pelicula;

public class PeliculaTest {

    @Test
    public void testConstructorYGetters() {
        // 1. Preparacion
        List<Actor> elenco = new ArrayList<>();
        elenco.add(new Actor("Tom Hanks", 60));

        // 2. Ejecucion
        Pelicula p = new Pelicula("Forrest Gump", 142, "Drama", "Paramount", elenco);

        // 3. Verificacion
        assertNotNull("El objeto pelicula no deberia ser nulo", p);
        assertEquals("El título deberia coincidir", "Forrest Gump", p.getTitulo());
        assertEquals("La duración deberia coincidir", 142, p.getDuracionEnMinutos());
        assertEquals("El género deberia coincidir", "Drama", p.getGenero());
        assertEquals("El estudio deberia coincidir", "Paramount", p.getEstudio());
        assertEquals("Deberia tener 1 actor", 1, p.getElenco().size());
    }

    @Test
    public void testToStringFormato() {
        // Probamos que el toString incluya los detalles clave
        List<Actor> elenco = new ArrayList<>();
        elenco.add(new Actor("Keanu Reeves", 50));
        
        Pelicula p = new Pelicula("Matrix", 136, "Sci-Fi", "Warner", elenco);
        
        String resultado = p.toString();
        
        // Verificamos que el texto contenga partes esenciales
        assertTrue("El toString debe contener el título", resultado.contains("Matrix"));
        assertTrue("El toString debe indicar que es Película", resultado.contains("Tipo: Película"));
        assertTrue("El toString debe contener al actor", resultado.contains("Keanu Reeves"));
    }
}