package EjercicioNotificaciones;
import javax.swing.JOptionPane;

public class SMS implements Notificable{
    public SMS(){
    }

    @Override
    public void enviar(String destino,String mensaje){
        String mensajeFormateado = formatear(mensaje);
        JOptionPane.showMessageDialog(
                null,
                "Enviando SMS a " + destino + "\nContenido: " + mensajeFormateado,
                "SMS Enviado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
