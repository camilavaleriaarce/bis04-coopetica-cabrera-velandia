package coopetica.presentacion;

import javax.swing.SwingUtilities;

/**
 * Punto de entrada del programa.
 *
 * @author Camila
 */
public class Main {

    /**
     * Abre la ventana principal.
     *
     * @param args no se usan
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
