package EjercicioListaR;

public class Cancion implements Reproducible {
    private final String titulo;
    private final String artista;
    private final int duracion;

    public Cancion(String titulo, String artista, int duracion) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracion = duracion;
    }
    @Override
    public String titulo() {
        return titulo + " - " + artista;
    }
    @Override
    public int duracionSeg() {
        return duracion;
    }
    @Override
    public void reproducir() {
        System.out.println("Reproduciendo canción: " + titulo());
    }
}
