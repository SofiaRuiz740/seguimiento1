package EjercicioDispositivosR;
import javax.swing.*;

public class Aireacondicionado implements Regulable {
    private int nivel;
    public Aireacondicionado() {
        this.nivel = NIVEL_MIN;
    }
    @Override
    public void subir(){
        if (nivel < NIVEL_MAX){
            nivel++;
        }else{
            JOptionPane.showMessageDialog(
                    null,
                    "Aire: Ya está al nivel máximo.",
                    "¡Atención!",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
    @Override
    public void bajar(){
        if (nivel > NIVEL_MIN){
            JOptionPane.showMessageDialog(
                    null,
                    "Aire: Ya está al nivel mínimo.",
                    "¡Atención!",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }
    @Override
    public int getNivel() {
        return nivel;
    }
}
