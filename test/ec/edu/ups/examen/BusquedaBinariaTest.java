package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;
import static ec.edu.ups.examen.ApoyoPruebas.*;

/** Actividad 3: cuatro comprobaciones independientes. No modificar. */
public class BusquedaBinariaTest {
    /** Busca todos los códigos sin dar por supuesto el orden inicial. */
    @Test(timeout = 2000)
    public void encuentraEnEntradaDesordenada() {
        List<Solicitud> datos = DatosEjemplo.crear();
        for (Solicitud s : datos) {
            assertSame("Debe devolver el objeto del código " + s.getCodigo(),
                    s, OperacionesSolicitudes.buscarBinaria(datos, s.getCodigo()));
        }
    }

    /** Comprueba ausencias antes, entre y después de los códigos existentes. */
    @Test(timeout = 2000)
    public void interpretaCualquierResultadoNegativo() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(30,"C","Redes",3,30),
            new Solicitud(10,"A","Redes",1,10)));
        assertNull(OperacionesSolicitudes.buscarBinaria(datos, 5));
        assertNull(OperacionesSolicitudes.buscarBinaria(datos, 20));
        assertNull(OperacionesSolicitudes.buscarBinaria(datos, 40));
    }

    /** Comprueba ausencia y presencia en entradas pequeñas. */
    @Test(timeout = 2000)
    public void admiteVaciaYUnElemento() {
        assertNull(OperacionesSolicitudes.buscarBinaria(new ArrayList<>(), 1));
        Solicitud s = new Solicitud(10,"A","Redes",1,10);
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(s));
        assertSame(s,OperacionesSolicitudes.buscarBinaria(datos,10));
        assertNull(OperacionesSolicitudes.buscarBinaria(datos,1));
        assertNull(OperacionesSolicitudes.buscarBinaria(datos,99));
    }

    /** Comprueba conservación de la entrada en consultas exitosas y fallidas. */
    @Test(timeout = 2000)
    public void noReordenaElOriginal() {
        List<Solicitud> datos = DatosEjemplo.crear();
        List<Solicitud> antes = new ArrayList<>(datos);
        assertSame(antes.get(2), OperacionesSolicitudes.buscarBinaria(datos,105));
        sinCambios(datos,antes);
        assertNull(OperacionesSolicitudes.buscarBinaria(datos,999));
        sinCambios(datos,antes);
    }
}
