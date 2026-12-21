package ec.edu.ups.examen;

import java.util.Comparator;
import java.util.List;

/** Programa preparado por el docente. No modificar. */
public final class Main {
    private Main() { }

    /** Ejecuta los cinco ejemplos; cada uno recibe datos nuevos e independientes. */
    public static void main(String[] args) {
        System.out.println("EXAMEN PRÁCTICO: SOLICITUDES DE SOPORTE");
        System.out.println("Complete únicamente OperacionesSolicitudes.java.");
        System.out.println("Este main muestra ejemplos; no sustituye las pruebas JUnit.");
        System.out.println("Los métodos pendientes se informan y los demás ejemplos continúan.");

        ejecutar("1. Búsqueda secuencial", () -> {
            List<Solicitud> datos = DatosEjemplo.crear();
            System.out.println("Esperado: solicitud 105 (Eva); código 999 ausente.");
            mostrarEncontrada(OperacionesSolicitudes.buscarSecuencial(datos, 105));
            mostrarEncontrada(OperacionesSolicitudes.buscarSecuencial(datos, 999));
        });

        ejecutar("2. Vista ordenada", () -> {
            List<Solicitud> datos = DatosEjemplo.crear();
            System.out.println("Esperado: [104, 102, 105, 107, 103, 106, 101].");
            mostrarLista("Vista", OperacionesSolicitudes.crearVistaOrdenada(datos));
            mostrarLista("Original (debe conservar su orden)", datos);
        });

        ejecutar("3. Búsqueda binaria de biblioteca", () -> {
            List<Solicitud> datos = DatosEjemplo.crear();
            System.out.println("Esperado: solicitud 105 (Eva); código 999 ausente.");
            mostrarEncontrada(OperacionesSolicitudes.buscarBinaria(datos, 105));
            mostrarEncontrada(OperacionesSolicitudes.buscarBinaria(datos, 999));
            mostrarLista("Original (debe conservar su orden)", datos);
        });

        ejecutar("4. Filtro combinado y primeros K", () -> {
            List<Solicitud> datos = DatosEjemplo.crear();
            System.out.println("Categoría REDES, prioridad mínima 3, K=3.");
            System.out.println("Esperado: [104, 105, 107].");
            mostrarLista("Resultado", OperacionesSolicitudes.filtrarYSeleccionar(
                    datos, "REDES", 3, 3));
            mostrarLista("Original (debe conservar su orden)", datos);
        });

        ejecutar("5. Burbuja con criterio recibido", () -> {
            List<Solicitud> datos = DatosEjemplo.crear();
            Comparator<Solicitud> porCodigo =
                    Comparator.comparingInt(Solicitud::getCodigo);
            System.out.println("Criterio preparado: código ascendente.");
            System.out.println("Esperado: [101, 102, 103, 104, 105, 106, 107].");
            OperacionesSolicitudes.ordenarBurbuja(datos, porCodigo);
            mostrarLista("Lista recibida después de burbuja", datos);
        });

        System.out.println("\nEjecute también Test Project / Probar proyecto para verificar los casos.");
    }

    /** Aísla cada ejemplo para que un método pendiente no impida probar otros. */
    private static void ejecutar(String titulo, Runnable ejemplo) {
        System.out.println("\n--- " + titulo + " ---");
        try {
            ejemplo.run();
        } catch (UnsupportedOperationException ex) {
            System.out.println("PENDIENTE O NO COMPLETADO: " + ex.getMessage());
        } catch (RuntimeException ex) {
            System.out.println("ERROR en el ejemplo: " + ex);
            ex.printStackTrace(System.out);
        }
    }

    /** Muestra presencia o ausencia sin acceder a un objeto nulo. */
    private static void mostrarEncontrada(Solicitud solicitud) {
        System.out.println(solicitud == null ? "No encontrada" : solicitud);
    }

    /** Presenta listas; no realiza filtros, búsquedas ni ordenamientos. */
    private static void mostrarLista(String titulo, List<Solicitud> lista) {
        System.out.println(titulo + ":");
        if (lista == null) {
            System.out.println("ERROR: se devolvió null donde corresponde una lista.");
            return;
        }
        if (lista.isEmpty()) System.out.println("  (sin resultados)");
        for (Solicitud s : lista) System.out.println("  " + s);
    }
}
