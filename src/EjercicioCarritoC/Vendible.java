package EjercicioCarritoC;

public interface Vendible {
    String getNombre();
    double getPrecio();
    default double precioFinal() {
        return getPrecio(); }
}
