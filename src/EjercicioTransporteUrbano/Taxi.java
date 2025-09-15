package EjercicioTransporteUrbano;

public class Taxi implements Transporte {
    private static final double tarifaBase = 3000;
    private static final double costoPorKm = 1000;

    public Taxi(){
    }
    @Override
    public void iniciarViaje(double km){
        System.out.println("Viaje en taxi de:" + km + "km");
        System.out.println("Costo total: $" + calcularTarifa(km));
    }
    @Override
    public double calcularTarifa(double km){
        return tarifaBase + (km * costoPorKm);
    }
}
