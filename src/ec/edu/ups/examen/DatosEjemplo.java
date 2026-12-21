package ec.edu.ups.examen;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Datos preparados por el docente. No modificar. */
public final class DatosEjemplo {
    private DatosEjemplo() { }

    /** Devuelve una lista nueva, modificable y desordenada en cada llamada. */
    public static List<Solicitud> crear() {
        return new ArrayList<>(Arrays.asList(
            new Solicitud(106, "Ana",  "Redes",    3, 40),
            new Solicitud(102, "Luis", "Software", 5, 20),
            new Solicitud(105, "Eva",  "Redes",    5, 20),
            new Solicitud(101, "Omar", "Hardware", 2, 60),
            new Solicitud(104, "Mia",  "Redes",    5, 10),
            new Solicitud(103, "Ivan", "Software", 3, 15),
            new Solicitud(107, "Noe",  "Redes",    5, 20)
        ));
    }
}
