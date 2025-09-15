package EjercicioMetodosDePagos;

public class TarjetaCredito implements Pago {
    private double tope;
    public TarjetaCredito(double tope){
        this.tope = tope;
    }

    @Override
    public boolean autorizar(double monto){
        return monto <= tope;
    }
    @Override
    public void cobrar(double monto){
        if (autorizar(monto)){
            tope -= monto;
            System.out.println("Pago con tarjeta exitoso,nuevo saldo disponible: "+ tope);
        } else{
            System.out.println("Pago con tarjeta rechazado,No tiene dinero suficiente");
        }
    }
    @Override
    public double getsaldo(){
        return tope;
    }
}
