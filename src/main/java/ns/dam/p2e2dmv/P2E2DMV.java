package ns.dam.p2e2dmv;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/** Punto de entrada para mostrar el panel conversor. */
public class P2E2DMV {

    public static void main(String[] args) {
        // Swing debe crear y modificar sus ventanas en el hilo grafico (EDT).
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Conversor de kilometros");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setContentPane(new PanelConversor());
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
