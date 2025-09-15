package EjercicioNotificaciones;
import javax.swing.JOptionPane;

public class Email implements Notificable{
    public Email(){
    }

    @Override
    public void enviar(String destino, String mensaje) {
        String mensajeFormateado = formatear(mensaje);
        JOptionPane.showMessageDialog(
                null,
                "Enviando SMS a " + destino + "\nContenido: " + mensajeFormateado,
                "Email Enviado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
