package EjercicioNotificaciones;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args){
        String numero = JOptionPane.showInputDialog(
                null,
                "Ingrese el numero del celular",
                "Ingrese el numero telefonico",
                JOptionPane.QUESTION_MESSAGE);

        String mensajeSms = JOptionPane.showInputDialog(
                null,
                "Ingrese el mensaje a enviar",
                "Ingrese el mensaje",
                JOptionPane.QUESTION_MESSAGE);
        Notificable sms = new SMS();
        sms.enviar(numero,mensajeSms);

        String correo = JOptionPane.showInputDialog(
                null,
                "Ingrese el correo para enviar",
                "Ingrese el correo",
                JOptionPane.QUESTION_MESSAGE);
        String mensajeCorreo = JOptionPane.showInputDialog(
                null,
                "Ingrese el mensaje a enviar",
                "Ingrese el mensaje",
                JOptionPane.QUESTION_MESSAGE);
        Notificable email = new Email();
        email.enviar(correo,mensajeCorreo);
    }
}
