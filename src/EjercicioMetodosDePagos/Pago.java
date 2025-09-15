package EjercicioMetodosDePagos;

public interface Pago {
    boolean autorizar(double monto);
    void cobrar(double monto);
    double getsaldo();
}
