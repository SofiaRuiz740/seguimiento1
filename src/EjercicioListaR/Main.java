package EjercicioListaR;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<Reproducible> cola = new ArrayList<>();

        cola.add(new Cancion("Bohemian Rhapsody", "Queen", 354));
        cola.add(new Cancion("Shape of You", "Ed Sheeran", 240));

        cola.add(new EpisodioPodcast("Historia de Roma", "Juan Pérez", 1800));
        cola.add(new EpisodioPodcast("Café con Código", "Laura Dev", 1500));

        int duracionTotal = 0;

        System.out.println("=== REPRODUCIENDO LISTA ===");
        for (Reproducible item : cola) {
            item.reproducir();
            duracionTotal += item.duracionSeg();
        }
        System.out.println("\nDuración total: " + duracionTotal + " segundos");
    }
}
