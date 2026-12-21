package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.Test;
import static org.junit.Assert.*;
import static ec.edu.ups.examen.ApoyoPruebas.*;

/** Actividad 4: cinco comprobaciones independientes. No modificar. */
public class FiltroSeleccionTest {
    /** Comprueba igualdad de categoría sin distinción de mayúsculas. */
    @Test(timeout = 2000)
    public void categoriaEsExactaSinDistinguirMayusculas() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(1,"A","Redes",3,10),
            new Solicitud(2,"B","Software",3,10),
            new Solicitud(3,"C","Redes externas",3,10)));
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"rEdEs",1,10),1);
    }

    /** Comprueba que ambos filtros se combinen y que el límite sea inclusivo. */
    @Test(timeout = 2000)
    public void combinaPrioridadYCategoria() {
        List<Solicitud> datos = new ArrayList<>(Arrays.asList(
            new Solicitud(1,"A","Redes",2,10),
            new Solicitud(2,"B","Redes",3,10),
            new Solicitud(3,"C","Software",5,10)));
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"Redes",3,10),2);
    }

    /** Comprueba que K se aplique después del orden con sus desempates. */
    @Test(timeout = 2000)
    public void primerosKSeEligenDespuesDeOrdenar() {
        List<Solicitud> datos = DatosEjemplo.crear();
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"REDES",3,3),104,105,107);
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"REDES",3,1),104);
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"REDES",3,4),104,105,107,106);
    }

    /** Comprueba menos coincidencias que K, ninguna y entrada vacía. */
    @Test(timeout = 2000)
    public void manejaResultadosEscasosYVacios() {
        List<Solicitud> datos = DatosEjemplo.crear();
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"Hardware",2,5),101);
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"Hardware",3,5));
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(datos,"Otra",1,5));
        codigos(OperacionesSolicitudes.filtrarYSeleccionar(new ArrayList<>(),"Redes",1,5));
    }

    /** Comprueba independencia del resultado y conservación del original. */
    @Test(timeout = 2000)
    public void devuelveListaIndependienteConObjetosOriginales() {
        List<Solicitud> datos = DatosEjemplo.crear();
        List<Solicitud> antes = new ArrayList<>(datos);
        List<Solicitud> resultado = OperacionesSolicitudes.filtrarYSeleccionar(datos,"Redes",3,3);
        codigos(resultado,104,105,107);
        assertNotSame(datos,resultado);
        for (Solicitud s : resultado) assertTrue(antes.contains(s));
        sinCambios(datos,antes);
        resultado.clear();
        sinCambios(datos,antes);
    }
}
