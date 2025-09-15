package EjercicioNotificaciones;

public interface Notificable {
    void enviar(String destino, String mensaje);
    //metodo default que tiene implementacion y se puede usar sin sobreescribir en las clases
    default String formatear(String mensaje){
        return "[INFO] " + mensaje ;
    }
}
