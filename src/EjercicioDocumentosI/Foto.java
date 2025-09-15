package EjercicioDocumentosI;
import javax.swing.*;

public class Foto implements Imprimible {
    int numeroFoto ;

    public Foto(int numeroFoto ) {
        this.numeroFoto = numeroFoto;
    }
    @Override
    public void imprimir(){
        JOptionPane.showMessageDialog(
                null,
                "Imprimiendo foto " + numeroFoto + " con" + paginas() + " página.",
                "Imprimir",
                JOptionPane.INFORMATION_MESSAGE);
    }
    @Override
    public int paginas(){
        return 1;
    }
}
