
package pract4;

import java.util.ArrayList;
import java.util.List;

/**
 * Catálogo simple de películas.
 * Permite agregar películas, listar información y buscar por título.
 */
public class Catalogo {

    private final ArrayList<Pelicula> peliculas;

    /**
     * Crea un catálogo vacío.
     */
    public Catalogo() {
        this.peliculas = new ArrayList<>();
    }

    /**
     * Agrega una película al catálogo.
     *
     * @param pelicula Objeto `Pelicula` a añadir
     */
    public void agregarPelicula(Pelicula pelicula) {
        peliculas.add(pelicula);
    }

    /**
     * Devuelve una representación en texto de todas las películas del catálogo,
     * usando `Pelicula.getInformacion()` para cada elemento.
     *
     * @return Texto con la lista de películas separadas por saltos de línea, o mensaje si vacío
     */
    public String getPeliculas() {
        if (peliculas.isEmpty()) {
            return "El catálogo está vacío";
        }
        StringBuilder lista = new StringBuilder();
        for (Pelicula p : peliculas) {
            lista.append(p.getInformacion()).append("\n");
        }
        return lista.toString();
    }

    /**
     * Busca una película por su título (sin distinguir mayúsculas/minúsculas).
     *
     * @param titulo Título a buscar
     * @return Mensaje con la película encontrada o indicando que no se encontró
     */
    public String buscarPeliculaPorTitulo(String titulo) {
        for (Pelicula p : peliculas) {
            if (p.getTitulo().equalsIgnoreCase(titulo)) {
                return "Película encontrada: " + p.getInformacion();
            }
        }
        return "No se encontró la película con título: " + titulo;
    }

    /**
     * Representación del catálogo con el total de películas registradas.
     *
     * @return Cadena con el total de películas
     */
    @Override
    public String toString() {
        return "Objeto Catalogo [Total de películas registradas: " + peliculas.size() + "]";
    }

    /**
     * Getter de la lista de películas (uso en pruebas).
     *
     * @return Lista mutable de películas
     */
    public List<Pelicula> getPeliculasList() {
        return peliculas;
    }

    /**
     * Devuelve el número de películas en el catálogo.
     *
     * @return Número de películas
     */
    public int getNumeroPeliculas() {
        return peliculas.size();
    }

    /**
     * Comprueba si una película dada es clásica (más de 25 años desde su estreno).
     *
     * @param pelicula Película a comprobar
     * @return {@code true} si la película es clásica, {@code false} en caso contrario
     */
    public boolean esClasico(Pelicula pelicula) {
        if (pelicula == null) return false;
        return pelicula.esClasico();
    }
}
