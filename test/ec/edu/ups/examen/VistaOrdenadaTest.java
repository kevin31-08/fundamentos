package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;
import static ec.edu.ups.examen.ApoyoPruebas.*;

/** Actividad 2: cinco comprobaciones independientes. No modificar. */
public class VistaOrdenadaTest {
    /** Aísla el criterio de prioridad descendente. */
    @Test(timeout = 2000)
    public void prioridadEsDescendente() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(1,"A","Redes",1,10),
            new Solicitud(2,"B","Redes",5,80),
            new Solicitud(3,"C","Redes",3,20)));
        codigos(OperacionesSolicitudes.crearVistaOrdenada(datos), 2,3,1);
    }

    /** Aísla el desempate por minutos ascendentes. */
    @Test(timeout = 2000)
    public void desempataPorMinutos() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(1,"A","Redes",4,50),
            new Solicitud(2,"B","Redes",4,10),
            new Solicitud(3,"C","Redes",4,30)));
        codigos(OperacionesSolicitudes.crearVistaOrdenada(datos), 2,3,1);
    }

    /** Aísla el desempate final por código ascendente. */
    @Test(timeout = 2000)
    public void desempataPorCodigo() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(30,"A","Redes",4,20),
            new Solicitud(10,"B","Redes",4,20),
            new Solicitud(20,"C","Redes",4,20)));
        codigos(OperacionesSolicitudes.crearVistaOrdenada(datos), 10,20,30);
    }

    /** Comprueba todos los criterios y que la lista devuelta sea independiente. */
    @Test(timeout = 2000)
    public void conservaOriginalYObjetos() {
        List<Solicitud> datos = DatosEjemplo.crear();
        List<Solicitud> antes = new ArrayList<>(datos);
        List<Solicitud> vista = OperacionesSolicitudes.crearVistaOrdenada(datos);
        codigos(vista,104,102,105,107,103,106,101);
        sinCambios(datos, antes);
        assertNotSame("Devuelva otra lista", datos, vista);
        for (Solicitud s : vista) assertTrue("Conserve los objetos originales", antes.contains(s));
        vista.clear();
        sinCambios(datos, antes);
    }

    /** Comprueba entradas vacías, unitarias, ordenadas e inversas. */
    @Test(timeout = 2000)
    public void admiteCasosPequenosYDistintosOrdenes() {
        List<Solicitud> vacia = new ArrayList<>();
        List<Solicitud> resultado = OperacionesSolicitudes.crearVistaOrdenada(vacia);
        codigos(resultado);
        assertNotSame(vacia, resultado);
        Solicitud s = new Solicitud(8,"A","Redes",2,15);
        List<Solicitud> una = new ArrayList<>(Arrays.asList(s));
        List<Solicitud> vista = OperacionesSolicitudes.crearVistaOrdenada(una);
        codigos(vista,8);
        assertSame(s,vista.get(0));
        assertNotSame(una,vista);
        Solicitud alta = new Solicitud(2,"B","Redes",5,10);
        List<Solicitud> ordenada = new ArrayList<>(Arrays.asList(alta,s));
        List<Solicitud> inversa = new ArrayList<>(Arrays.asList(s,alta));
        codigos(OperacionesSolicitudes.crearVistaOrdenada(ordenada),2,8);
        codigos(OperacionesSolicitudes.crearVistaOrdenada(inversa),2,8);
    }
}
