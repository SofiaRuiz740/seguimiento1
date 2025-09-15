package EjercicioEnchufable;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner =new Scanner(System.in);
        System.out.println("¿Que dispositivo deseas encender?");
        System.out.print("1.Lampara");
        System.out.print(" 2.Ventilador");
        int eleccion =scanner.nextInt();

        Enchufable dispositivo;
        switch (eleccion){
            case 1:
                dispositivo = new Lampara();
                break;
            case 2:
                dispositivo = new Ventilador();
                break;
            default:
                System.out.println("Ingrese una opcion validad");
             return;
        }
        dispositivo.encender();
        System.out.println("Esta encendido?"+ dispositivo.estaEncendido());
        dispositivo.apagar();
        System.out.println("Esta encendido?"+ dispositivo.estaEncendido());

        scanner.close();
    }
}
