package EjerciciosObjetosL;

public class PaqueteEnvio implements Localizable {
    private double lat;
    private double lon;

    public PaqueteEnvio(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
    }

    @Override
    public String ubicacionActual(){
        return "Paquete en lat: " + lat + ", lon: " + lon;
    }

    @Override
    public void mover(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
    }
}
