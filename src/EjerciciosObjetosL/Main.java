package EjerciciosObjetosL;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        Localizable perro = new PerroChip(0.2,1.7);
        Localizable paquete = new PaqueteEnvio(12,3.5);

        System.out.println(perro.ubicacionActual());
        System.out.println(paquete.ubicacionActual());

        System.out.println("\nMover paquete:");
        System.out.print("Nueva latitud: ");
        double nuevaLatPaquete = scanner.nextDouble();
        System.out.print("Nueva longitud: ");
        double nuevaLonPaquete = scanner.nextDouble();
        paquete.mover(nuevaLatPaquete, nuevaLonPaquete);


        System.out.println("\nMover perro:");
        System.out.print("Nueva latitud: ");
        double nuevaLatPerro = scanner.nextDouble();
        System.out.print("Nueva longitud: ");
        double nuevaLonPerro = scanner.nextDouble();
        perro.mover(nuevaLatPerro, nuevaLonPerro);

        System.out.println("\nUbicaciones actualizadas:");
        System.out.println(paquete.ubicacionActual());
        System.out.println(perro.ubicacionActual());

        scanner.close();
    }
}
