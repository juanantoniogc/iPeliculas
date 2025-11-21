package es.iescarrillo.ipeliculas;

import java.io.Serializable;
import java.util.Date;

public class Pelicula implements Serializable {
    public String titulo;
    public String genero;
    public String director;
    public Date fecha;
    public int imagen;
    public int estrellas;
    public String descripcionCorta;
    public String descripcion;

    /**
     * Constructor de la clase Pelicula con todos los atributos
     *
     * @param titulo El titulo de la pelicula
     * @param genero El genero de la pelicula
     * @param director El director de la pelicula
     * @param fecha La fecha de estreno de la pelicula
     * @param imagen El recurso de la imagen de la pelicula
     * @param estrellas El numero de estrellas de la calificacion
     * @param descripcionCorta Descripcion corta de la pelicula
     * @param descripcion Descripcion larga de la pelicula
     */
    public Pelicula(String titulo, String genero, String director, Date fecha, int imagen, int estrellas, String descripcionCorta, String descripcion) {
        this.titulo = titulo;
        this.genero = genero;
        this.director = director;
        this.fecha = fecha;
        this.imagen = imagen;
        this.estrellas = estrellas;
        this.descripcionCorta = descripcionCorta;
        this.descripcion = descripcion;
    }

    /**
     * Constructor de la clase Pelicula sin imagen, con una imagen predeterminada
     *
     * @param titulo El titulo de la pelicula
     * @param genero El genero de la pelicula
     * @param director El director de la pelicula
     * @param fecha La fecha de estreno de la pelicula
     * @param estrellas El numero de estrellas de la calificacion
     * @param descripcionCorta Descripcion corta de la pelicula
     * @param descripcion Descripcion larga de la pelicula
     */
    public Pelicula(String titulo, String genero, String director, Date fecha, int estrellas, String descripcionCorta, String descripcion) {
        this.titulo = titulo;
        this.genero = genero;
        this.director = director;
        this.fecha = fecha;
        this.imagen = R.drawable.sinimagen2;  // Las peliculas que no tengan imagen, se les pondra por defecto esta imagen
        this.estrellas = estrellas;
        this.descripcionCorta = descripcionCorta;
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el titulo de la pelicula
     *
     * @return El titulo de la pelicula
     */
    public String getTitulo() {
        return titulo;
    }

    /**
     * Establece el titulo de la pelicula
     *
     * @param titulo El nuevo titulo para la pelicula
     */
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    /**
     * Obtiene el genero de la pelicula
     *
     * @return El genero de la pelicula
     */
    public String getGenero() {
        return genero;
    }

    /**
     * Establece el genero de la pelicula
     *
     * @param genero El nuevo genero para la pelicula
     */
    public void setGenero(String genero) {
        this.genero = genero;
    }

    /**
     * Obtiene el director de la pelicula
     *
     * @return El director de la pelicula
     */
    public String getDirector() {
        return director;
    }

    /**
     * Establece el director de la pelicula
     *
     * @param director El nuevo director para la pelicula
     */
    public void setDirector(String director) {
        this.director = director;
    }

    /**
     * Obtiene la fecha de estreno de la pelicula
     *
     * @return La fecha de estreno de la pelicula
     */
    public Date getFecha() {
        return fecha;
    }

    /**
     * Establece la fecha de estreno de la pelicula
     *
     * @param fecha La nueva fecha de estreno de la pelicula
     */
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    /**
     * Obtiene la imagen de la pelicula
     *
     * @return Devuelve la imagen de la pelicula
     */
    public int getImagen() {
        return imagen;
    }

    /**
     * Establece la imagen de la pelicula
     *
     * @param imagen Devuelve la imagen de la pelicula
     */
    public void setImagen(int imagen) {
        this.imagen = imagen;
    }

    /**
     * Obtiene la calificacion en estrellas de la pelicula
     *
     * @return El numero de estrellas de la calificacion
     */
    public int getEstrellas() {
        return estrellas;
    }

    /**
     * Establece la calificacion en estrellas de la pelicula
     *
     * @param estrellas El nuevo numero de estrellas para la pelicula
     */
    public void setEstrellas(int estrellas) {
        this.estrellas = estrellas;
    }

    /**
     * Obtiene la descripcion corta de la pelicula
     *
     * @return La descripcion corta de la pelicula
     */
    public String getDescripcionCorta() {
        return descripcionCorta;
    }

    /**
     * Establece la descripcion corta de la pelicula
     *
     * @param descripcionCorta La nueva descripcion corta de la pelicula
     */
    public void setDescripcionCorta(String descripcionCorta) {
        this.descripcionCorta = descripcionCorta;
    }

    /**
     * Obtiene la descripcion de la pelicula
     *
     * @return La descripcion de la pelicula
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Establece la descripcion de la pelicula
     *
     * @param descripcion La nueva descripcion de la pelicula
     */
    public void setDescripcion(String descripcion) {

        this.descripcion = descripcion;
    }
}
