package EjercicioListaR;

public class EpisodioPodcast implements Reproducible {
    private final String titulo;
    private final String anfitrion;
    private final int duracion; // en segundos

    public EpisodioPodcast(String titulo, String anfitrion, int duracion) {
        this.titulo = titulo;
        this.anfitrion = anfitrion;
        this.duracion = duracion;
    }
    @Override
    public String titulo() {
        return "Podcast: " + titulo + " (con " + anfitrion + ")";
    }
    @Override
    public int duracionSeg() {
        return duracion;
    }
    @Override
    public void reproducir() {
        System.out.println("Reproduciendo episodio de podcast: " + titulo());
    }
}

