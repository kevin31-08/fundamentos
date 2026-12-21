package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;
import static ec.edu.ups.examen.ApoyoPruebas.*;

/** Actividad 1: tres comprobaciones independientes. No modificar. */
public class BusquedaSecuencialTest {
    /** Comprueba coincidencias inicial, intermedia y final en datos desordenados. */
    @Test(timeout = 2000)
    public void encuentraEnDistintasPosiciones() {
        List<Solicitud> datos = DatosEjemplo.crear();
        List<Solicitud> antes = new ArrayList<>(datos);
        assertSame(datos.get(0), OperacionesSolicitudes.buscarSecuencial(datos, 106));
        assertSame(datos.get(2), OperacionesSolicitudes.buscarSecuencial(datos, 105));
        assertSame(datos.get(6), OperacionesSolicitudes.buscarSecuencial(datos, 107));
        sinCambios(datos, antes);
    }

    /** Comprueba ausencia sin modificar la entrada. */
    @Test(timeout = 2000)
    public void devuelveNullCuandoNoExiste() {
        List<Solicitud> datos = DatosEjemplo.crear();
        List<Solicitud> antes = new ArrayList<>(datos);
        assertNull(OperacionesSolicitudes.buscarSecuencial(datos, 999));
        sinCambios(datos, antes);
    }

    /** Comprueba listas de tamaño cero y uno. */
    @Test(timeout = 2000)
    public void admiteVaciaYUnElemento() {
        assertNull(OperacionesSolicitudes.buscarSecuencial(new ArrayList<>(), 105));
        Solicitud unica = new Solicitud(9, "Una", "Redes", 1, 5);
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(unica));
        assertSame(unica, OperacionesSolicitudes.buscarSecuencial(datos, 9));
        assertNull(OperacionesSolicitudes.buscarSecuencial(datos, 10));
    }
}
