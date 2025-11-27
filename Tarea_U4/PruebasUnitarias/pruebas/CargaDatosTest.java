package pruebas;

import static org.junit.Assert.*;
import org.junit.Test;
import org.junit.Before;
import org.junit.After;
import java.io.*;
import java.util.List;
import datos.CargaDatos;
import modelo.Pelicula;

public class CargaDatosTest {

    private final String ARCHIVO_TEST = "peliculas_test.csv";

    @Before
    public void setUp() throws IOException {
        // Antes del test, creamos un archivo CSV temporal
        // Formato: Titulo,Duracion,Genero,Estudio,Actor-Edad
        FileWriter writer = new FileWriter(ARCHIVO_TEST);
        writer.write("PeliculaTest,100,TestGenero,EstudioTest,Pepe-25\n");
        writer.close();
    }

    @Test
    public void testCargarPeliculas() {
        CargaDatos cargador = new CargaDatos();
        
        // Llamamos al método que lee el archivo
        List<Pelicula> resultados = cargador.cargarPeliculas(ARCHIVO_TEST);

        // Verificaciones
        assertNotNull("La lista no debería ser nula", resultados);
        assertFalse("La lista no debería estar vacía", resultados.isEmpty());
        assertEquals("Debería haber leído 1 película", 1, resultados.size());

        // Verificar datos internos
        Pelicula p = resultados.get(0);
        assertEquals("PeliculaTest", p.getTitulo());
        assertEquals("EstudioTest", p.getEstudio());
    }

    @After
    public void tearDown() {
        // Al terminar, borramos el archivo basura para dejar todo limpio
        File archivo = new File(ARCHIVO_TEST);
        if (archivo.exists()) {
            archivo.delete();
        }
    }
}