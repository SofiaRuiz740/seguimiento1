package EjercicioCarritoC;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ArrayList<Vendible> carrito = new ArrayList<>();

        carrito.add(new Producto("Laptop", 1500));
        carrito.add(new Producto("Mouse", 25));

        carrito.add(new Servicio("Instalación", 100));
        carrito.add(new Servicio("Garantía extendida", 200));

        double total = 0;
        System.out.println("=== TICKET DE COMPRA ===");
        for (Vendible item : carrito) {
            System.out.println(item.getNombre() + " - $" + item.precioFinal());
            total += item.precioFinal();
        }

        System.out.println("-------------------------");
        System.out.println("TOTAL: $" + total);
    }
}
