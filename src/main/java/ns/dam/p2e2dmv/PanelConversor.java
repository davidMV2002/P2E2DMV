package ns.dam.p2e2dmv;

import java.awt.GridLayout;
import java.util.Locale;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/** Panel para convertir kilometros a millas o metros. */
public class PanelConversor extends JPanel {

    // Constantes para evitar escribir distinto los nombres de las unidades.
    static final String MILLAS = "Millas";
    static final String METROS = "Metros";

    // Controles que forman el formulario.
    final JTextField campoKilometros = new JTextField(12);
    final JComboBox<String> selectorUnidad = new JComboBox<>(
            new String[]{MILLAS, METROS}
    );
    final JButton botonConvertir = new JButton("Convertir");
    final JLabel etiquetaResultado = new JLabel("—");

    public PanelConversor() {
        // GridLayout(0, 2) crea las filas necesarias con dos columnas.
        setLayout(new GridLayout(0, 2, 8, 8));

        add(new JLabel("Kilometros:"));
        add(campoKilometros);
        // Los controles se agregan en parejas: una etiqueta y su control.
        add(new JLabel("Convertir a:"));
        add(selectorUnidad);
        add(new JLabel());
        add(botonConvertir);
        add(new JLabel("Resultado:"));
        add(etiquetaResultado);

        // Al pulsar, se lee el campo, se calcula y se actualiza la etiqueta.
        botonConvertir.addActionListener(evento -> convertir());
    }

    private void convertir() {
        // Quita espacios y acepta coma o punto como separador decimal.
        String entrada = campoKilometros.getText().trim().replace(',', '.');

        try {
            // Si el texto no es numerico, parseDouble lanza NumberFormatException.
            double kilometros = Double.parseDouble(entrada);
            // No se aceptan distancias negativas ni valores no finitos.
            if (!Double.isFinite(kilometros) || kilometros < 0) {
                mostrarError();
                return;
            }

            String unidad = (String) selectorUnidad.getSelectedItem();
            double resultado;
            if (METROS.equals(unidad)) {
                // Un kilometro equivale a 1000 metros.
                resultado = kilometros * 1000;
            } else {
                // Un kilometro equivale aproximadamente a 0.621371 millas.
                resultado = kilometros * 0.621371;
            }

            // Se muestran dos decimales y se fija el punto decimal.
            etiquetaResultado.setText(String.format(
                    Locale.ROOT, "%.2f %s", resultado, unidad.toLowerCase(Locale.ROOT)
            ));
        } catch (NumberFormatException ex) {
            // Informa del error en el panel sin cerrar la aplicacion.
            mostrarError();
        }
    }

    private void mostrarError() {
        etiquetaResultado.setText("Error: introduce kilometros validos.");
    }
}
