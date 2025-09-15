package EjercicioTransporteUrbano;

public class BiciCompartida implements Transporte {
    private static final double precioPorkm = 1000;
    private static final double minutoAKm = 0.2;

    public BiciCompartida() {
    }

    @Override
    public void iniciarViaje(double minutos) {
        double km = minutos * minutoAKm;
        System.out.println("Viaje en bici de " + minutos + " minutos (~" + km + " km).");
        System.out.println("Costo total: $" + calcularTarifa(minutos));
    }

    @Override
    public double calcularTarifa(double minutos) {
        double km = minutos * minutoAKm;
        return km * precioPorkm;
    }
}
