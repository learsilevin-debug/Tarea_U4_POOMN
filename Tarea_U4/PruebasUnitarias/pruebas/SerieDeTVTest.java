package pruebas;

import static org.junit.Assert.*;
import org.junit.Test;
import java.util.ArrayList;
import java.util.List;
import modelo.SerieDeTV;
import modelo.Temporada;

public class SerieDeTVTest {

    @Test
    public void testCreacionSerie() {
        // 1. Crear temporadas de prueba
        List<Temporada> temporadas = new ArrayList<>();
        temporadas.add(new Temporada(1, 10)); 
        temporadas.add(new Temporada(2, 8));  
        
        // 2. Crear la serie
        SerieDeTV serie = new SerieDeTV("Breaking Bad", 50, "Drama", 5, temporadas);
        
        // 3. Verificar datos
        assertEquals("Breaking Bad", serie.getTitulo());
        assertEquals(5, serie.getNumTemporadas());
        assertEquals(2, serie.getTemporadas().size()); 
    }

    @Test
    public void testToStringConTemporadas() {
        List<Temporada> temporadas = new ArrayList<>();
        temporadas.add(new Temporada(1, 20));
        
        SerieDeTV serie = new SerieDeTV("Friends", 22, "Comedia", 10, temporadas);
        
        String texto = serie.toString();
        
        assertTrue(texto.contains("Friends"));
        assertTrue(texto.contains("Temp 1")); 
        assertTrue(texto.contains("20 episodios"));
    }
}