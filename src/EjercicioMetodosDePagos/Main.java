package EjercicioMetodosDePagos;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        Pago tarjeta = new TarjetaCredito(100000);
        Pago efectivo = new BilleteraEfectivo(50000);

        System.out.println("Ingrese el meotodo de pago: ");
        System.out.print("1. Tarjeta de credito ");
        System.out.print(" 2. Efectivo");
        int opcion = scanner.nextInt();

        System.out.println("Ingrese el monto a pagar: ");
        double monto = scanner.nextDouble();
        Pago p;
        switch (opcion){
            case 1:
                p = tarjeta;
                break;
            case 2:
                p = efectivo;
                break;
            default:
                System.out.println("Opcion ingresada invalida");
                scanner.close();
                return;
        }
        p.cobrar(monto);
        p.getsaldo();
        scanner.close();
    }
}
