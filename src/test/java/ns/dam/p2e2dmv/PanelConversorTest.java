package ns.dam.p2e2dmv;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PanelConversorTest {

    @Test
    void seleccionInicialEsMillas() {
        Edt.run(() -> {
            // Arrange: crear un panel nuevo con su seleccion inicial.
            PanelConversor panel = new PanelConversor();

            // Assert: la opcion seleccionada por defecto es Millas.
            assertEquals(PanelConversor.MILLAS, panel.selectorUnidad.getSelectedItem());
        });
    }

    @Test
    void convierteKilometrosAMillas() {
        Edt.run(() -> {
            PanelConversor panel = new PanelConversor();
            panel.campoKilometros.setText("10");

            // Act: 10 km x 0.621371 = 6.21 millas, aproximadamente.
            panel.botonConvertir.doClick(0);

            // Assert: se muestra el resultado redondeado a dos decimales.
            assertEquals("6.21 millas", panel.etiquetaResultado.getText());
        });
    }

    @Test
    void cambiaSeleccionYConvierteAMetros() {
        Edt.run(() -> {
            PanelConversor panel = new PanelConversor();
            panel.selectorUnidad.setSelectedItem(PanelConversor.METROS);
            panel.campoKilometros.setText("2.5");

            panel.botonConvertir.doClick(0);

            // 2.5 kilometros equivalen a 2500 metros.
            assertEquals("2500.00 metros", panel.etiquetaResultado.getText());
        });
    }

    @Test
    void admiteCero() {
        Edt.run(() -> {
            PanelConversor panel = new PanelConversor();
            panel.campoKilometros.setText("0");

            panel.botonConvertir.doClick(0);

            // Cero es un valor valido y su conversion tambien es cero.
            assertEquals("0.00 millas", panel.etiquetaResultado.getText());
        });
    }

    @Test
    void muestraErrorConTextoInvalidoYSeRecuperaAlCorregirlo() {
        Edt.run(() -> {
            PanelConversor panel = new PanelConversor();
            panel.campoKilometros.setText("abc");

            panel.botonConvertir.doClick(0);

            // Primero comprobamos que el texto incorrecto produce un aviso.
            assertTrue(panel.etiquetaResultado.getText().startsWith("Error:"));

            // Corregir el valor y pulsar otra vez debe quitar el error.
            panel.campoKilometros.setText("2");
            panel.botonConvertir.doClick(0);

            assertEquals("1.24 millas", panel.etiquetaResultado.getText());
        });
    }
}
