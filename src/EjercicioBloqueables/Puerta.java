package EjercicioBloqueables;

public class Puerta implements Bloqueable{
    private boolean bloqueado;

    public Puerta() {
        bloqueado = false;
    }
    @Override
    public void bloquear() {
        bloqueado = true;
        System.out.println("La puerta ha sido bloqueada");
    }
    @Override
    public void desbloquear() {
        bloqueado = false;
        System.out.println("La puerta ha sido desbloqueada");
    }
    @Override
    public boolean estaBloqueado() {
        return bloqueado;
    }
}
