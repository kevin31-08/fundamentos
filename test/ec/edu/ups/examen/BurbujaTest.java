package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.Test;
import static org.junit.Assert.*;
import static ec.edu.ups.examen.ApoyoPruebas.*;

/** Actividad 5: tres comprobaciones independientes. No modificar. */
public class BurbujaTest {
    /** Comprueba que el método respete reglas externas ascendentes y descendentes. */
    @Test(timeout = 2000)
    public void utilizaElComparadorRecibido() {
        List<Solicitud> a = DatosEjemplo.crear();
        OperacionesSolicitudes.ordenarBurbuja(a,
                Comparator.comparingInt(Solicitud::getCodigo));
        codigos(a,101,102,103,104,105,106,107);
        List<Solicitud> b = DatosEjemplo.crear();
        OperacionesSolicitudes.ordenarBurbuja(b,
                Comparator.comparingInt(Solicitud::getCodigo).reversed());
        codigos(b,107,106,105,104,103,102,101);
        List<Solicitud> c = DatosEjemplo.crear();
        // Valores positivos/negativos que no se limitan a 1 y -1.
        OperacionesSolicitudes.ordenarBurbuja(c,
                (x,y) -> 17 * Integer.compare(x.getCodigo(),y.getCodigo()));
        codigos(c,101,102,103,104,105,106,107);
    }

    /** Comprueba tamaños pequeños, empates y estabilidad con otro atributo. */
    @Test(timeout = 2000)
    public void admiteCasosPequenosYConservaEmpates() {
        List<Solicitud> vacia = new ArrayList<>();
        Comparator<Solicitud> prioridad = Comparator.comparingInt(Solicitud::getPrioridad);
        OperacionesSolicitudes.ordenarBurbuja(vacia,prioridad);
        codigos(vacia);
        Solicitud s = new Solicitud(8,"A","Redes",3,10);
        List<Solicitud> una = new ArrayList<>(Arrays.asList(s));
        OperacionesSolicitudes.ordenarBurbuja(una,prioridad);
        assertSame(s,una.get(0));
        Solicitud t = new Solicitud(2,"B","Redes",3,50);
        Solicitud u = new Solicitud(9,"C","Redes",1,10);
        List<Solicitud> empates = new ArrayList<>(Arrays.asList(s,t,u));
        OperacionesSolicitudes.ordenarBurbuja(empates,prioridad);
        codigos(empates,9,8,2);
        assertSame(s,empates.get(1));
        assertSame(t,empates.get(2));
    }

    /** Comprueba salida temprana contando llamadas al comparador. */
    @Test(timeout = 2000)
    public void saleTrasUnaPasadaSinIntercambios() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(1,"A","Redes",1,10),
            new Solicitud(2,"B","Redes",2,10),
            new Solicitud(3,"C","Redes",3,10),
            new Solicitud(4,"D","Redes",4,10),
            new Solicitud(5,"E","Redes",5,10)));
        AtomicInteger llamadas = new AtomicInteger();
        Comparator<Solicitud> contador = (x,y) -> {
            llamadas.incrementAndGet();
            return Integer.compare(x.getCodigo(),y.getCodigo());
        };
        OperacionesSolicitudes.ordenarBurbuja(datos,contador);
        codigos(datos,1,2,3,4,5);
        assertEquals("Una pasada completa: n-1 comparaciones",4,llamadas.get());
    }
}
