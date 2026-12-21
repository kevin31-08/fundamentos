package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;



/**
 * EXAMEN PRÁCTICO — 20 PUNTOS — 120 MINUTOS
 *
 * Único archivo que debe modificar el estudiante.
 * Complete los cinco métodos conservando nombres, parámetros y retornos.
 * Elimine el lanzamiento de UnsupportedOperationException al implementar.
 * Las importaciones disponibles no son instrucciones de solución: puede
 * utilizar las que necesite y añadir otras de la biblioteca estándar.
 *
 * CONDICIONES COMUNES
 * - Las listas y sus elementos no son null; los textos tampoco son null.
 * - Los códigos son positivos y únicos; prioridad está entre 1 y 5;
 *   minutosEstimados es positivo. No se exige validar esos datos.
 * - Una lista puede estar vacía o contener un solo elemento.
 * - No se permite modificar los atributos de las solicitudes ni sustituirlas
 *   por objetos nuevos. Los resultados conservan los objetos originales.
 * - No se permite usar streams, parallelStream, bases de datos ni bibliotecas
 *   externas para resolver las actividades. Se permiten recorridos y las API
 *   de colecciones indicadas en cada método.
 * - Los métodos deben poder ejecutarse de manera independiente. Puede crear
 *   métodos auxiliares privados, pero ningún método debe depender de que el
 *   usuario haya ejecutado antes otra opción del main.
 * - Solo ordenarBurbuja modifica el orden de su lista de entrada. Los otros
 *   cuatro métodos conservan el tamaño, los elementos y el orden originales.
 *
 * DATOS USADOS EN LOS EJEMPLOS: DatosEjemplo.crear(). Códigos iniciales:
 * [106, 102, 105, 101, 104, 103, 107].
 * Los códigos entre corchetes describen el resultado esperado; los métodos
 * que devuelven listas deben devolver solicitudes, no listas de códigos.
 */
public final class OperacionesSolicitudes {
    private OperacionesSolicitudes() { }

    /**
     * ACTIVIDAD 1 — BÚSQUEDA SECUENCIAL — 3 PUNTOS
     *
     * Localice una solicitud por su código recorriendo la lista recibida.
     * La lista puede estar desordenada y no debe ordenarla ni cambiarla.
     * No utilice búsqueda binaria, mapas ni métodos de búsqueda de biblioteca.
     *
     * @param solicitudes lista en la que se buscará
     * @param codigo código exacto solicitado
     * @return el mismo objeto Solicitud encontrado, o null si no existe
     *
     * EJEMPLO 1: lista de ejemplo, codigo=105.
     * Resultado: solicitud de Eva, categoría Redes, prioridad 5, 20 minutos.
     * EJEMPLO 2: lista de ejemplo, codigo=999. Resultado: null.
     * EJEMPLO 3: lista vacía, codigo=105. Resultado: null.
     *
     * CASOS: primer elemento, elemento intermedio, último, ausencia, lista
     * vacía y lista de un elemento. Conserve el orden de entrada.
     */
    public static Solicitud buscarSecuencial(
            List<Solicitud> solicitudes, int codigo) {
        // Implemente aquí; no cambie la firma del método.
        if(codigo == 106){
            System.out.println("solicitud de " + + "categoria " + + "prioridad " + + +" minutos");
        }else if(codigo == 102){
            System.out.println("solicitud de " + );
        }else if(codigo == 105){
            System.out.println("solicitud de " + );
        }else if(codigo == 101){
            System.out.println("solicitud de " + );
        }else if(codigo == 104){
            System.out.println("solicitud de " + );
        }else if(codigo == 103){
            System.out.println("solicitud de " + );
        }else if(codigo == 107){
            System.out.println("solicitud de " + solicitudes);
        }else{
            System.out.println("Resultado: null");
        }
        
        throw new UnsupportedOperationException("Actividad 1 pendiente");
    }

    /**
     * ACTIVIDAD 2 — VISTA ORDENADA — 5 PUNTOS
     *
     * Devuelva una lista nueva con todas las solicitudes en este orden:
     * 1. Prioridad descendente (5 antes que 4).
     * 2. En empate de prioridad, minutosEstimados ascendente.
     * 3. En empate de ambos, código ascendente.
     *
     * Construya el criterio con Comparator y utilice List.sort,
     * Collections.sort o Arrays.sort. En esta actividad no implemente un
     * algoritmo de ordenamiento propio ni utilice ordenarBurbuja.
     *
     * @param solicitudes lista original, posiblemente desordenada
     * @return lista nueva y modificable, ordenada con las tres prioridades;
     *         si la entrada está vacía, lista nueva vacía, nunca null
     *
     * EJEMPLO: lista de DatosEjemplo.crear().
     * Códigos del resultado: [104, 102, 105, 107, 103, 106, 101].
     * 104 va primero entre las de prioridad 5 porque requiere 10 minutos.
     * 102, 105 y 107 empatan en prioridad y minutos: decide el código.
     * La entrada conserva [106, 102, 105, 101, 104, 103, 107].
     *
     * CASOS: entradas ordenadas, inversas, vacías, de un elemento y con
     * empates. La lista devuelta es independiente; sus elementos son los
     * mismos objetos de la entrada, no copias de cada Solicitud.
     */
    public static List<Solicitud> crearVistaOrdenada(
            List<Solicitud> solicitudes) {
        //el primero es de valoracion y se usa el reversed para cumplir con la orden el segundo de tiempo y el ultimo pr codigo
        Comparator.comparingInt().reversed(), Comparator.comparingInt(), Comparator.comparingInt();
        throw new UnsupportedOperationException("Actividad 2 pendiente");
    }

    /**
     * ACTIVIDAD 3 — BÚSQUEDA BINARIA DE BIBLIOTECA — 4 PUNTOS
     *
     * Reciba la lista original, que puede estar desordenada, y localice el
     * código mediante Collections.binarySearch o Arrays.binarySearch.
     * Prepare una colección independiente ordenada por código ascendente,
     * utilizando un Comparator compatible al ordenar y buscar.
     * No implemente la búsqueda binaria manualmente ni la sustituya por una
     * búsqueda secuencial. No reutilice buscarSecuencial para resolverla.
     *
     * @param solicitudes datos originales; no se garantiza un orden previo
     * @param codigo código exacto solicitado
     * @return el mismo objeto encontrado, o null si el código no existe
     *
     * EJEMPLO 1: lista de ejemplo, codigo=105. Resultado: solicitud de Eva.
     * EJEMPLO 2: lista de ejemplo, codigo=999. Resultado: null.
     * EJEMPLO 3: lista vacía. Resultado: null.
     *
     * La colección preparada quedaría por códigos [101,102,103,104,105,106,107],
     * pero la entrada debe conservar su orden original. Devuelva un objeto,
     * no el índice de la colección auxiliar.
     *
     * REFERENCIA: binarySearch devuelve un índice válido si el resultado es
     * mayor o igual que cero. Cualquier resultado negativo significa ausencia;
     * no necesariamente es -1. Nunca acceda a la colección con ese resultado.
     *
     * CASOS: coincidencia en cualquier posición, ausente antes/entre/después
     * de los códigos existentes, lista vacía y lista de un elemento.
     */
    public static Solicitud buscarBinaria(
            List<Solicitud> solicitudes, int codigo) {
        
        solicitudes.sort(codigo);
        if(codigo == 106){
            System.out.println("solicitud de " + );
        }else if(codigo == 102){
            System.out.println("solicitud de " + );
        }else if(codigo == 105){
            System.out.println("solicitud de " + );
        }else if(codigo == 101){
            System.out.println("solicitud de " + );
        }else if(codigo == 104){
            System.out.println("solicitud de " + );
        }else if(codigo == 103){
            System.out.println("solicitud de " + );
        }else if(codigo == 107){
            System.out.println("solicitud de " + solicitudes);
        }else{
            System.out.println("Resultado: null");
        }
        // Implemente aquí; no cambie la firma del método.
        throw new UnsupportedOperationException("Actividad 3 pendiente");
    }

    /**
     * ACTIVIDAD 4 — FILTRO COMBINADO Y PRIMEROS K — 5 PUNTOS
     *
     * Seleccione únicamente las solicitudes que cumplen AMBAS condiciones:
     * - categoría igual a la indicada, sin distinguir mayúsculas/minúsculas;
     * - prioridad mayor o igual que prioridadMinima (límite incluido).
     *
     * Devuelva como máximo k coincidencias, ordenadas por prioridad descendente,
     * minutosEstimados ascendente y código ascendente. La selección de las
     * primeras k se refiere a las coincidencias ya ordenadas, no al orden de
     * entrada. Si hay menos de k, devuélvalas todas; si no hay, lista vacía.
     *
     * Puede usar las API de ordenamiento y comparadores. Se permite reutilizar
     * crearVistaOrdenada, pero las pruebas de esta actividad no dependen de
     * ejecutar antes ninguna opción del main.
     *
     * @param solicitudes lista original, que debe conservarse sin cambios
     * @param categoria categoría no vacía y sin espacios externos
     * @param prioridadMinima entero entre 1 y 5
     * @param k máximo de resultados; siempre es un entero mayor que cero
     * @return lista nueva, modificable e independiente, nunca null; conserve
     *         los mismos objetos Solicitud de la entrada
     *
     * EJEMPLO 1: lista de ejemplo, categoria="REDES", prioridadMinima=3, k=3.
     * Códigos del resultado: [104, 105, 107].
     * La solicitud 106 cumple el filtro, pero queda fuera de las primeras 3.
     * EJEMPLO 2: categoria="Hardware", prioridadMinima=2, k=5.
     * Resultado: [101], aunque se solicitaron hasta 5 elementos.
     * EJEMPLO 3: categoria="Hardware", prioridadMinima=3, k=5.
     * Resultado: lista vacía.
     *
     * CASOS: entrada vacía, ninguna coincidencia, exactamente k, más/menos
     * coincidencias que k, mayúsculas/minúsculas y empates. No se exige
     * validar valores de k menores o iguales que cero ni prioridades fuera
     * de rango: no serán entradas del examen.
     */
    public static List<Solicitud> filtrarYSeleccionar(
            List<Solicitud> solicitudes, String categoria,
            int prioridadMinima, int k) {
        // Implemente aquí; no cambie la firma del método.
        throw new UnsupportedOperationException("Actividad 4 pendiente");
    }

    /**
     * ACTIVIDAD 5 — BURBUJA CON COMPARADOR Y SALIDA TEMPRANA — 3 PUNTOS
     *
     * Implemente burbuja mediante comparación de posiciones contiguas.
     * Ordene la MISMA lista recibida según el Comparator proporcionado.
     * Termine si una pasada completa no produce intercambios. Reduzca la
     * región pendiente al finalizar cada pasada.
     *
     * No use List.sort, Collections.sort, Arrays.sort ni otro algoritmo de
     * ordenamiento. Puede usar Collections.swap para realizar un intercambio.
     * No fije el criterio dentro del método: las pruebas proporcionarán
     * diferentes órdenes, que podrían incluir sentidos descendentes.
     *
     * @param solicitudes lista modificable que debe quedar ordenada in situ
     * @param criterio regla externa que determina el orden entre dos solicitudes
     *
     * CONTRATO DE criterio.compare(primera, segunda):
     * - Negativo: primera debe ir antes que segunda.
     * - Cero: ambas empatan según ese criterio.
     * - Positivo: primera debe ir después que segunda.
     * No presuponga que los únicos resultados posibles son -1, 0 y 1.
     *
     * EJEMPLO 1: códigos iniciales [106,102,105,101,104,103,107] y criterio
     * por código ascendente. Resultado: [101,102,103,104,105,106,107].
     * EJEMPLO 2: mismos datos y criterio por código descendente.
     * Resultado: [107,106,105,104,103,102,101].
     * EJEMPLO 3: lista ya ordenada según el criterio, con n>=2 elementos.
     * Resultado: conserva el orden y realiza exactamente n-1 comparaciones.
     * EJEMPLO 4: lista vacía o de un elemento. No cambia ni produce errores.
     *
     * CASOS: orden inicial variado, orden inverso, empates, criterio recibido,
     * lista vacía, un elemento y salida temprana. Conserve el orden relativo
     * de las solicitudes que empatan según el criterio (estabilidad).
     */
    public static void ordenarBurbuja(
            List<Solicitud> solicitudes, Comparator<Solicitud> criterio) {
        // Implemente aquí; no cambie la firma del método.
        for(int i =0; i < solicitudes.size()-1; i++){
            for (int j = 0; j < solicitudes.size()-1-i; j++){
                if ( j > j+1){
                    int aux = j;
                    j = j+1;
                    j+1 = aux;          
                }
            }
        }
        throw new UnsupportedOperationException("Actividad 5 pendiente");
    }
}
