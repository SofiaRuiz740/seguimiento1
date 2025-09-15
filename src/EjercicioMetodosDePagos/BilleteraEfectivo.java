package EjercicioMetodosDePagos;

public class BilleteraEfectivo implements Pago{
    private double tope;
    public BilleteraEfectivo(double tope){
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
            System.out.println("Pago en efectivo exitoso,su nuevo saldo es: "+ tope);
        }else{
            System.out.println("Pago en efectivo rechazado,No tiene dinero suficiente");
        }
    }
    @Override
    public double getsaldo(){
        return tope;
    }

}
