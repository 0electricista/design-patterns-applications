package es.us.dp1.boletin.ej2;

// TODO anotación jpatterns. (Esta clase ya está hecha: es el objeto sobre el que actúan los comandos.)
public class Documento {

    private final StringBuilder contenido = new StringBuilder();

    public String getTexto() {
        return contenido.toString();
    }

    public void insertar(int posicion, String texto) {
        contenido.insert(posicion, texto);
    }

    /** Borra y devuelve el texto borrado. */
    public String borrar(int posicion, int longitud) {
        int fin = Math.min(posicion + longitud, contenido.length());
        String borrado = contenido.substring(posicion, fin);
        contenido.delete(posicion, fin);
        return borrado;
    }
}
