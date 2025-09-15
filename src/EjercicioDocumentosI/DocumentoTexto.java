package EjercicioDocumentosI;
import javax.swing.*;

public class DocumentoTexto implements Imprimible {
    private final String texto;

    public DocumentoTexto(String texto ){
        this.texto = texto;
    }

    @Override
    public void imprimir() {
        JOptionPane.showMessageDialog(
                null,
                "Imprimiendo documento de texto... con: " + paginas() + " páginas.",
                "Imprimir",
                JOptionPane.INFORMATION_MESSAGE);
    }
    @Override
    public int paginas (){
        return (int) Math.ceil((double) texto.length() / 50);
    }
}
