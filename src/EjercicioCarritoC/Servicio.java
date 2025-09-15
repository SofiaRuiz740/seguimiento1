package EjercicioCarritoC;

public class Servicio implements Vendible {
    private String nombre;
    private double precio;

    public Servicio(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    @Override
    public String getNombre() {
        return nombre;
    }
    @Override
    public double getPrecio() {
        return precio;
    }
    @Override
    public double precioFinal() {
        return getPrecio() * 0.9;
    }
}
