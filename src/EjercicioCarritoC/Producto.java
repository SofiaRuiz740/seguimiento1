package EjercicioCarritoC;

public class Producto implements Vendible{
    private final String  nombre;
    private final double  precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }
    @Override
    public String getNombre() {
        return nombre;
    }
    @Override
    public double getPrecio() {
        return  precio;
    }
}
