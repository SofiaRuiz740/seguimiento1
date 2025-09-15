package EjercicioDocumentosI;
import javax.swing.JOptionPane;

public class Main {
    public static void main(String[] args){
        String texto = JOptionPane.showInputDialog(
                null,
                "Ingrese el texto: ",
                "Datos",
                JOptionPane.QUESTION_MESSAGE);
        Imprimible documento = new DocumentoTexto(texto);
        documento.imprimir();
        int paginasTexto = documento.paginas();

        int numeroFoto = Integer.parseInt(JOptionPane.showInputDialog(
                null,
                "Ingrese cantidad de fotos a imprimir: ",
                "Datos",
                JOptionPane.QUESTION_MESSAGE));
        int paginasFotos = 0;
        for (int i = 0; i < numeroFoto; i++) {
            Foto foto = new Foto(i + 1);
            foto.imprimir();
            paginasFotos += foto.paginas();
        }
        int totalPaginas = paginasTexto + paginasFotos;

        JOptionPane.showMessageDialog(
                null,
                "Resumen de impresión:\n" +
                        "- Páginas del documento de texto: " + paginasTexto + "\n" +
                        "- Páginas de fotos: " + paginasFotos + "\n" +
                        "- Total de páginas impresas: " + totalPaginas,
                "Resumen",
                JOptionPane.INFORMATION_MESSAGE);
    }
}