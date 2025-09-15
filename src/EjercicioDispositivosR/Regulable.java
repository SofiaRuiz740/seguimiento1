package EjercicioDispositivosR;

public interface Regulable {
    public static final int NIVEL_MIN = 0;
    public static final  int NIVEL_MAX = 5;

    void subir();
    void bajar();
    int getNivel();
}
