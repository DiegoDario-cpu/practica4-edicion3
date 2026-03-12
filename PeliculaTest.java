package pract4;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

/**
 * Colección de pruebas unitarias para la clase {@link Pelicula}.
 * Cada método verifica el comportamiento de un aspecto concreto de la
 * implementación como constructores, getters y representación en cadena.
 */
public class PeliculaTest {

    /**
     * Constructor por defecto para PeliculaTest.
     */
    public PeliculaTest() {
        // Constructor vacío para documentación
    }

    /**
     * Verifica que el constructor inicializa correctamente los campos y que
     * los getters devuelven los valores esperados.
     */
    @Test
    void testConstructorAndGetters() {
        Pelicula pelicula = new Pelicula("El Señor de los Anillos", "Peter Jackson", 2001, "Fantasía", 178);

        assertEquals("El Señor de los Anillos", pelicula.getTitulo());
        assertEquals("Peter Jackson", pelicula.getDirector());
        assertEquals(2001, pelicula.getAnio());
        assertEquals("Fantasía", pelicula.getGenero());
        assertEquals(178, pelicula.getDuracion());
    }

    /**
     * Comprueba que el método {@code getInformacion()} devuelve una cadena
     * con todos los datos de la película formateados correctamente.
     */
    @Test
    void testGetInformacion() {
        Pelicula pelicula = new Pelicula("Forrest Gump", "Robert Zemeckis", 1994, "Drama", 142);
        String info = pelicula.getInformacion();

        assertEquals("Título: Forrest Gump, Director: Robert Zemeckis, Año: 1994, Género: Drama, Duración: 142 min.", info);
    }

    /**
     * Asegura que {@code toString()} produce la representación esperada,
     * incluyendo la indicación de si la película es clásica.
     */
    @Test
    void testToString() {
        Pelicula pelicula = new Pelicula("Matrix", "Lana Wachowski", 1999, "Ciencia Ficción", 136);
        String str = pelicula.toString();

        assertEquals("Pelicula [Título: Matrix, Director: Lana Wachowski, Año: 1999, Género: Ciencia Ficción, Duración: 136 min. | ¿Es clásica?: Sí]", str);
    }
}