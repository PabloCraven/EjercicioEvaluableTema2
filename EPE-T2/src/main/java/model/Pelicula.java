package model;

public class Pelicula {
    private int id;
    private String titulo;
    private int año;
    private String genero;

                            //aqui id no seriviria de nada, ya que en la base de datos lo he modificado para que se autoincremente al añadir una pelicula nueva.
    public Pelicula(int id, String titulo,int año,String genero) {
        this.id = id;
        this.titulo = titulo;
        this.genero = genero;
        this.año = año;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getAño() {
        return año;
    }

    public void setAño(int año) {
        this.año = año;
    }

    @Override
    public String toString() {
        return "Pelicula:" + "id=" + id + ", titulo='" + titulo + '\'' + ", año=" + año + ", genero='" + genero;
    }
}
