package EjercicioBloqueables;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        Bloqueable puerta = new Puerta();

        System.out.println("Configura tu app:");
        System.out.print("Elige un PIN para tu app: ");
        int pinElegido = scanner.nextInt();
        Bloqueable app = new AppMovil(pinElegido);

        System.out.println("\n--- Prueba con Puerta ---");
        puerta.bloquear();
        System.out.println("¿Puerta bloqueada? " + puerta.estaBloqueado());
        puerta.desbloquear();
        System.out.println("¿Puerta bloqueada? " + puerta.estaBloqueado());

        System.out.println("\n--- Prueba con AppMovil ---");
        app.bloquear();
        System.out.println("¿App bloqueada? " + app.estaBloqueado());
        app.desbloquear();
        System.out.println("¿App bloqueada? " + app.estaBloqueado());

        scanner.close();
    }
}
