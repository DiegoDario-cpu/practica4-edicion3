package pract4;


/**
 * Representa una película con título, director, año de estreno, género y duración.
 * Proporciona métodos para obtener información formateada y comprobar si es clásica.
 */
public class Pelicula {
    
    private final String titulo;
    private final String director;
    private final int añoEstreno;
    private final String genero;
    private final int duracion;

    /**
     * Crea una nueva instancia de `Pelicula`.
     *
     * @param titulo     Título de la película
     * @param director   Nombre del director
     * @param añoEstreno Año de estreno
     * @param genero     Género de la película
     * @param duracion   Duración en minutos
     */
    public Pelicula(String titulo, String director, int añoEstreno, String genero, int duracion) {
        this.titulo = titulo;
        this.director = director;
        this.añoEstreno = añoEstreno;
        this.genero = genero;
        this.duracion = duracion;
    }

    /**
     * Devuelve una cadena con la información completa de la película, con etiquetas.
     * Ejemplo: "Título: X, Director: Y, Año: Z, Género: G, Duración: N min.".
     *
     * @return Información completa formateada de la película
     */
    public String getInformacion(){
        return "Título: " + titulo + ", Director: " + director + 
               ", Año: " + añoEstreno + ", Género: " + genero + 
               ", Duración: " + duracion + " min.";
    }
    /**
     * Indica si la película se considera clásica (más de 25 años desde su estreno).
     *
     * @return {@code true} si es clásica, {@code false} en caso contrario
     */
    public boolean esClasico(){
        int añoActual=2026;
        return (añoActual - añoEstreno)>25;
    }

    /**
     * Obtiene el título de la película.
     *
     * @return Título
     */
    public String getTitulo(){
        return titulo;
    }

    
    /**
     * Representación en texto de la película, incluye la información y si es clásica.
     *
     * @return Cadena descriptiva
     */
    @Override
    public String toString() {
        return "Pelicula [" + getInformacion() + " | ¿Es clásica?: " + (esClasico() ? "Sí" : "No") + "]";
    }

    /**
     * Obtiene el nombre del director.
     *
     * @return Director
     */
    public String getDirector() {
        return director;
    }

    /**
     * Obtiene el año de estreno.
     *
     * @return Año de estreno
     */
    public int getAnio() {
        return añoEstreno;
    }

    /**
     * Obtiene el género de la película.
     *
     * @return Género
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Obtiene la duración en minutos.
     *
     * @return Duración en minutos
     */
    public int getDuracion() {
        return duracion;
    }
    }


