package EjercicioDispositivosR;
import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        Regulable aire = new Aireacondicionado();
        Regulable calefactor = new Calefactor();
        for (int i = 0; i < 3; i++) {
            aire.subir();
        }
        JOptionPane.showMessageDialog(
                null,
                "Nivel del aire acondicionado: " + aire.getNivel(),
                "Nivel actual",
                JOptionPane.INFORMATION_MESSAGE);

        while (calefactor.getNivel() < Regulable.NIVEL_MAX) {
            calefactor.subir();
        }
        JOptionPane.showMessageDialog(
                null,
                "Nivel del calefactor: " + calefactor.getNivel(),
                "Nivel actual",
                JOptionPane.INFORMATION_MESSAGE);

        aire.bajar();
        JOptionPane.showMessageDialog(
                null,
                "Nivel del aire después de bajar: " + aire.getNivel(),
                "Nivel actual",
                JOptionPane.INFORMATION_MESSAGE);


        while (calefactor.getNivel() > Regulable.NIVEL_MIN) {
            calefactor.bajar();
        }
        JOptionPane.showMessageDialog(
                null,
                "Nivel del calefactor después de bajar todo: " + calefactor.getNivel(),
                "Nivel actual",
                JOptionPane.INFORMATION_MESSAGE);
    }
    }
