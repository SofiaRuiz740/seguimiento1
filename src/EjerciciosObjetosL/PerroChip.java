package EjerciciosObjetosL;

public class PerroChip implements Localizable{
    private double lat;
    private double lon;

    public PerroChip(double lat, double lon){
        this.lat = lat;
        this.lon = lon;
    }

    @Override
    public String ubicacionActual(){
        return "Perro con chip en lat: " + lat + ", lon: " + lon;
    }

    @Override
    public void mover(double lat, double lon) {
        this.lat = lat;
        this.lon = lon;
    }
}
