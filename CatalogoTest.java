package pract4;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Pruebas unitarias para la clase {@link Catalogo}.
 * Cubre operaciones como agregar películas, buscar por título (con y sin distinción de mayúsculas),
 * listar películas y manejar casos de catálogo vacío.
 */
public class CatalogoTest {

    /**
     * Constructor por defecto para CatalogoTest.
     */
    public CatalogoTest() {
        // Constructor vacío para documentación
    }

    private Catalogo catalogo;
    private Pelicula pelicula1;
    private Pelicula pelicula2;
    
    /**
     * Inicializa un catálogo vacío y películas de prueba antes de cada test.
     */
    @BeforeEach
    public void setUp() {
        catalogo = new Catalogo();
        pelicula1 = new Pelicula("El Señor de los Anillos", "Peter Jackson", 2001, "Fantasía", 178);
        pelicula2 = new Pelicula("Forrest Gump", "Robert Zemeckis", 1994, "Drama", 142);
    }
    
    /**
     * Verifica que agregar películas incremente correctamente el contador.
     */
    @Test
    public void testAgregarPelicula() {
        assertEquals(0, catalogo.getNumeroPeliculas());
        
        catalogo.agregarPelicula(pelicula1);
        assertEquals(1, catalogo.getNumeroPeliculas());
        
        catalogo.agregarPelicula(pelicula2);
        assertEquals(2, catalogo.getNumeroPeliculas());
    }
    
    /**
     * Comprueba que {@code getPeliculas()} liste todas las películas agregadas.
     */
    @Test
    public void testGetPeliculas() {
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);
        
        String listaPeliculas = catalogo.getPeliculas();
        
        assertTrue(listaPeliculas.contains("El Señor de los Anillos"));
        assertTrue(listaPeliculas.contains("Forrest Gump"));
        assertTrue(listaPeliculas.contains("2001"));
        assertTrue(listaPeliculas.contains("1994"));
    }
    
    /**
     * Testea la búsqueda exitosa de una película por título exacto.
     */
    @Test
    public void testBuscarPeliculaPorTituloExistente() {
        catalogo.agregarPelicula(pelicula1);
        catalogo.agregarPelicula(pelicula2);
        
        String resultado = catalogo.buscarPeliculaPorTitulo("Forrest Gump");
        assertTrue(resultado.contains("Forrest Gump"));
        assertTrue(resultado.contains("1994"));
    }
    
    /**
     * Verifica el mensaje cuando se busca un título inexistente.
     */
    @Test
    public void testBuscarPeliculaPorTituloNoExistente() {
        catalogo.agregarPelicula(pelicula1);
        
        String resultado = catalogo.buscarPeliculaPorTitulo("Titanic");
        assertEquals("No se encontró la película con título: Titanic", resultado);
    }
    
    /**
     * Asegura que la búsqueda sea insensible a mayúsculas/minúsculas.
     */
    @Test
    public void testBuscarPeliculaPorTituloCaseInsensitive() {
        catalogo.agregarPelicula(pelicula1);
        
        String resultado = catalogo.buscarPeliculaPorTitulo("el señor de los anillos");
        assertTrue(resultado.contains("El Señor de los Anillos"));
    }
    
    /**
     * Confirma que un catálogo vacío devuelva el mensaje apropiado.
     */
    @Test
    public void testCatalogoVacio() {
        String resultado = catalogo.getPeliculas();
        assertEquals("El catálogo está vacío", resultado);
    }
}