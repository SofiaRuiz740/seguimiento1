package EjercicioTransporteUrbano;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el tipo de vehiculo");
        System.out.print("-Taxi ");
        System.out.println("-Bicicompartida");
        System.out.print("Opción: ");
        String opcion = scanner.nextLine().toLowerCase();

        switch (opcion) {
            case "taxi":
                System.out.print("Ingrese los kilómetros a recorrer: ");
                double km = scanner.nextDouble();
                Transporte taxi  = new Taxi();
                taxi.iniciarViaje(km);
                break;

            case "bicicompartida":
                System.out.print("Ingrese los minutos de uso de la bicicleta: ");
                double minutos = scanner.nextDouble();
                Transporte bicicleta = new BiciCompartida();
                bicicleta.iniciarViaje(minutos);
                break;

            default:
                System.out.println("Opción inválida. Debe ingresar 'taxi' o 'bicicompartida'.");
                break;
        }
        scanner.close();
    }
}
