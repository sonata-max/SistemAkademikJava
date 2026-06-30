package javaaplication_hello;

/**
 * @author sonat
 */
public class JavaAplication_hello {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // Memanggil dan menampilkan form InputNilai ke layar
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                new InputNilai().setVisible(true);
            }
        });
    }
}