package EjercicioBloqueables;
import java.util.Scanner;

public class AppMovil implements Bloqueable {
    private boolean bloqueada;
    private final int PIN;

    public AppMovil(int pin) {
        this.PIN = pin;
        this.bloqueada = true;
    }

    @Override
    public void bloquear() {
        bloqueada = true;
        System.out.println("La app ha sido bloqueada.");
    }

    @Override
    public void desbloquear() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el PIN para desbloquear la app: ");
        int intento = scanner.nextInt();
        if (intento == PIN) {
            bloqueada = false;
            System.out.println("App desbloqueada correctamente.");
        } else {
            System.out.println("PIN incorrecto. La app sigue bloqueada.");
        }
    }

    @Override
    public boolean estaBloqueado() {
        return bloqueada;
    }
}
