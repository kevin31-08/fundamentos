package ec.edu.ups.examen;

/** Modelo completo proporcionado por el docente. No modificar. */
public final class Solicitud {
    private final int codigo;
    private final String solicitante;
    private final String categoria;
    private final int prioridad;
    private final int minutosEstimados;

    /** Construye una solicitud; en el examen todos los datos son válidos. */
    public Solicitud(int codigo, String solicitante, String categoria,
                     int prioridad, int minutosEstimados) {
        this.codigo = codigo;
        this.solicitante = solicitante;
        this.categoria = categoria;
        this.prioridad = prioridad;
        this.minutosEstimados = minutosEstimados;
    }

    /** Devuelve el código único de la solicitud. */
    public int getCodigo() { return codigo; }

    /** Devuelve el nombre del solicitante. */
    public String getSolicitante() { return solicitante; }

    /** Devuelve la categoría de atención. */
    public String getCategoria() { return categoria; }

    /** Devuelve la prioridad: 1 es la menor y 5 la mayor. */
    public int getPrioridad() { return prioridad; }

    /** Devuelve el tiempo estimado, en minutos. */
    public int getMinutosEstimados() { return minutosEstimados; }

    /** Presenta los atributos para que el main pueda mostrar resultados. */
    @Override
    public String toString() {
        return String.format("%d | %-5s | %-8s | prioridad=%d | %d min",
                codigo, solicitante, categoria, prioridad, minutosEstimados);
    }
}
