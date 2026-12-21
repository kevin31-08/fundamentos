package ec.edu.ups.examen;

import java.util.List;
import static org.junit.Assert.*;

/** Utilidades de presentación de expectativas; no contiene soluciones. */
final class ApoyoPruebas {
    private ApoyoPruebas() { }

    /** Comprueba tamaño y orden de códigos frente a una expectativa explícita. */
    static void codigos(List<Solicitud> actual, int... esperados) {
        assertNotNull("El resultado debe ser una lista, no null", actual);
        assertEquals("Cantidad de resultados", esperados.length, actual.size());
        for (int i = 0; i < esperados.length; i++) {
            assertEquals("Código en índice " + i, esperados[i], actual.get(i).getCodigo());
        }
    }

    /** Comprueba que la entrada mantiene exactamente los objetos y el orden. */
    static void sinCambios(List<Solicitud> original, List<Solicitud> antes) {
        assertEquals("No cambie el tamaño original", antes.size(), original.size());
        for (int i = 0; i < antes.size(); i++) {
            assertSame("No cambie objeto u orden en índice " + i, antes.get(i), original.get(i));
        }
    }
}
