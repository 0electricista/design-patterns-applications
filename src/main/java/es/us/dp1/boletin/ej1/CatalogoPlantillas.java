package es.us.dp1.boletin.ej1;

import java.util.HashMap;
import java.util.Map;

/** Registro de prototipos: guarda reservas "modelo" y entrega copias. */
public class CatalogoPlantillas {

    private final Map<String, Reserva> plantillas = new HashMap<>();

    public void registrar(String clave, Reserva plantilla) {
        plantillas.put(clave, plantilla.clone()); // guardamos una copia: nadie puede tocar la plantilla
    }

    public Reserva crearDesde(String clave, String cliente) {
        Reserva plantilla = plantillas.get(clave);
        if (plantilla == null)
            throw new IllegalArgumentException("No existe la plantilla " + clave);
        Reserva copia = plantilla.clone();
        copia.setCliente(cliente);
        return copia;
    }
}
